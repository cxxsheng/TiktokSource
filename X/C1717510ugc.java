package X;

import Y.AComparatorS78S0000000_25;
import android.content.Context;
import android.text.SpannableStringBuilder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RichTextInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0ugc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1717510ugc {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZLLL(Context context, String str) {
        if (EmojiViewHelper.LIZJ(context, str) == 1) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ(String str, Context context, Message message) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(message, "message");
        if (Intrinsics.areEqual(str, "lite_interaction")) {
            return false;
        }
        int msgType = message.getMsgType();
        Object contentObj = message.getContentObj();
        if (contentObj == null) {
            contentObj = C1754270vdu.LIZIZ().LJLIL(message, true);
        }
        if (!(contentObj instanceof TextContent)) {
            contentObj = null;
        }
        return LIZ(msgType, context, (TextContent) contentObj);
    }

    public static boolean LIZIZ(Context context, String text, List list) {
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(text, "text");
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            IMModuleTag iMModuleTag = IMModuleTag.EMOJI;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SmallEmojiChecker remove mention before, ssb.len=");
            sb.append(text.length());
            IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
            boolean z = false;
            if (list != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    C1717130ug0 c1717130ug0 = (C1717130ug0) obj;
                    if (c1717130ug0.LJ() == 0 && c1717130ug0.LIZJ() != null) {
                        arrayList.add(obj);
                    }
                }
                Iterator it = arrayList.iterator();
                string = text;
                while (it.hasNext()) {
                    String strLIZLLL = ((C1717130ug0) it.next()).LIZLLL();
                    if (strLIZLLL != null) {
                        string = StringsKt__StringsJVMKt.replace$default(string, strLIZLLL, "", false, 4, (Object) null);
                        z = true;
                    }
                }
                if (z) {
                    string = StringsKt__StringsKt.trim((CharSequence) string).toString();
                }
            } else {
                string = text;
            }
            boolean zLIZLLL = LIZLLL(context, string);
            IMModuleTag iMModuleTag2 = IMModuleTag.EMOJI;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SmallEmojiChecker isSystemEmojiMsg checkText");
            sb2.append(string);
            sb2.append(",ret=");
            sb2.append(zLIZLLL);
            sb2.append(", costTime=");
            sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
            IMLog2.LIZ(iMModuleTag2, StringBuilderCache.release(sb2), null);
            return zLIZLLL;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.danmuemojipage.sma41", "isonlsysemms", "java/lang/Exception", ProfileManager.VERSION);
            IMModuleTag iMModuleTag3 = IMModuleTag.EMOJI;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("SmallEmojiChecker isSystemEmojiMsg error fallback2text=");
            sb3.append(text);
            IMLog2.LIZJ(iMModuleTag3, StringBuilderCache.release(sb3));
            return LIZLLL(context, text);
        }
    }

    public static boolean LIZ(int i, Context context, TextContent textContent) {
        String string;
        boolean z = false;
        if ((i != 7 && i != 104) || textContent == null) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList<RichTextInfo> richTextInfos = textContent.getRichTextInfos();
        if (richTextInfos != null && !richTextInfos.isEmpty()) {
            try {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(textContent.getText());
                IMModuleTag iMModuleTag = IMModuleTag.EMOJI;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SmallEmojiChecker remove mention before, ssb.len=");
                sb.append(spannableStringBuilder.length());
                IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
                ArrayList arrayList = new ArrayList();
                Iterator<RichTextInfo> it = richTextInfos.iterator();
                while (it.hasNext()) {
                    RichTextInfo next = it.next();
                    if (next.getInfoType() == 1) {
                        arrayList.add(next);
                    }
                }
                for (RichTextInfo richTextInfo : CollectionsKt___CollectionsKt.reversed(CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS78S0000000_25(62)))) {
                    if (richTextInfo.getLocation() + richTextInfo.getLength() <= spannableStringBuilder.length()) {
                        spannableStringBuilder.replace(richTextInfo.getLocation(), richTextInfo.getLocation() + richTextInfo.getLength(), (CharSequence) "");
                        IMModuleTag iMModuleTag2 = IMModuleTag.EMOJI;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("SmallEmojiChecker remove mention, location=");
                        sb2.append(richTextInfo.getLocation());
                        sb2.append(", length=");
                        sb2.append(richTextInfo.getLength());
                        IMLog2.LIZ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                        z = true;
                    } else {
                        IMModuleTag iMModuleTag3 = IMModuleTag.EMOJI;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("SmallEmojiChecker isSystemEmojiMsg error fallback, location=");
                        sb3.append(richTextInfo.getLocation());
                        sb3.append(", length=");
                        sb3.append(richTextInfo.getLength());
                        sb3.append(",text=");
                        sb3.append(textContent.getText());
                        IMLog2.LIZJ(iMModuleTag3, StringBuilderCache.release(sb3));
                        return LIZLLL(context, textContent.getText());
                    }
                }
                if (z) {
                    string = StringsKt__StringsKt.trim(spannableStringBuilder).toString();
                } else {
                    string = spannableStringBuilder.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                }
                boolean zLIZLLL = LIZLLL(context, string);
                IMLog2.LIZ(IMModuleTag.EMOJI, "SmallEmojiChecker isSystemEmojiMsg checkText" + string + ",ret=" + zLIZLLL + ", costTime=" + (System.currentTimeMillis() - jCurrentTimeMillis), null);
                return zLIZLLL;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.danmuemojipage.sma41", "chpurcon2con11em", "java/lang/Exception", ProfileManager.VERSION);
                IMModuleTag iMModuleTag4 = IMModuleTag.EMOJI;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("SmallEmojiChecker isSystemEmojiMsg error fallback2text=");
                sb4.append(textContent.getText());
                IMLog2.LIZJ(iMModuleTag4, StringBuilderCache.release(sb4));
                return LIZLLL(context, textContent.getText());
            }
        }
        return LIZLLL(context, textContent.getText());
    }
}
