package X;

import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.base.model.message.IDanmakuRichTextMessage;
import com.bytedance.android.live.base.model.message.IPrivilegeScreenChatMessage;
import com.bytedance.android.live.base.model.message.IScreenMessage;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rTN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1593980rTN {
    public static final Boolean LIZ = C1414410mnk.LIZ.getValue();

    public static CharSequence LIZIZ(InterfaceC1594020rTR message, float f, boolean z) {
        Intrinsics.checkNotNullParameter(message, "message");
        CharSequence chatContent = message.getChatContent();
        if (message instanceof IDanmakuRichTextMessage) {
            chatContent = new SpannableStringBuilder(((IDanmakuRichTextMessage) message).getRenderSpan());
        }
        if (message instanceof C1594030rTS) {
            C1594030rTS c1594030rTS = (C1594030rTS) message;
            if (c1594030rTS.a instanceof IDanmakuRichTextMessage) {
                chatContent = new SpannableStringBuilder(((IDanmakuRichTextMessage) c1594030rTS.a).getRenderSpan());
            }
        }
        try {
            if (chatContent instanceof SpannableStringBuilder) {
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) chatContent;
                Iterator it = ArrayIteratorKt.iterator(spannableStringBuilder.getSpans(0, ((SpannableStringBuilder) chatContent).length(), ForegroundColorSpan.class));
                while (it.hasNext()) {
                    spannableStringBuilder.removeSpan((ForegroundColorSpan) it.next());
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.bar.dan4", "gdancon2", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("DanmakuSpanStringHelper", e.toString());
        }
        if (z) {
            chatContent = chatContent.toString();
        }
        SpannableString spannableStringLJI = C1585130rF6.LJI(chatContent, f);
        if (spannableStringLJI == null) {
            return "";
        }
        return spannableStringLJI;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r3v5, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v8 */
    public static CharSequence LIZ(IBaseLiveMessage data, boolean z, boolean z2, float f) {
        boolean z3;
        boolean z4;
        Intrinsics.checkNotNullParameter(data, "data");
        String strLIZ = "";
        if (data instanceof IPrivilegeScreenChatMessage) {
            IPrivilegeScreenChatMessage iPrivilegeScreenChatMessage = (IPrivilegeScreenChatMessage) data;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (iPrivilegeScreenChatMessage.getRenderSpan() != null) {
                Spannable renderSpan = iPrivilegeScreenChatMessage.getRenderSpan();
                try {
                    if (renderSpan instanceof SpannableString) {
                        SpannableString spannableString = (SpannableString) renderSpan;
                        Iterator it = ArrayIteratorKt.iterator(spannableString.getSpans(0, ((SpannableString) renderSpan).length(), ForegroundColorSpan.class));
                        while (it.hasNext()) {
                            spannableString.removeSpan((ForegroundColorSpan) it.next());
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.int.bar.dan4", "gpri10scrcha3mecon2", "java/lang/Exception", ProfileManager.VERSION);
                    ALogger.e("DanmakuSpanStringHelper", e.toString());
                }
                if (iPrivilegeScreenChatMessage.getUser() != null) {
                    if (LIZ.booleanValue()) {
                        strLIZ = "\u200e".concat(C1587960rJf.LIZ(iPrivilegeScreenChatMessage.getUser(), z2));
                    } else {
                        strLIZ = C1587960rJf.LIZ(iPrivilegeScreenChatMessage.getUser(), z2);
                        Intrinsics.checkNotNull(strLIZ);
                    }
                }
                if (strLIZ.length() > 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (z4) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strLIZ);
                    sb.append((char) 65306);
                    spannableStringBuilder.append((CharSequence) StringBuilderCache.release(sb));
                    spannableStringBuilder.setSpan(new StyleSpan(1), 0, spannableStringBuilder.length(), 33);
                }
                spannableStringBuilder.append((CharSequence) C1585130rF6.LJI(renderSpan, f));
                return spannableStringBuilder;
            }
            if (iPrivilegeScreenChatMessage.getUser() != null) {
                if (LIZ.booleanValue()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append((char) 8206);
                    sb2.append(C1587960rJf.LIZ(iPrivilegeScreenChatMessage.getUser(), z2));
                    strLIZ = StringBuilderCache.release(sb2);
                } else {
                    strLIZ = C1587960rJf.LIZ(iPrivilegeScreenChatMessage.getUser(), z2);
                    Intrinsics.checkNotNull(strLIZ);
                }
            }
            String content = iPrivilegeScreenChatMessage.getContent();
            if (strLIZ.length() > 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(strLIZ);
                sb3.append((char) 65306);
                spannableStringBuilder.append((CharSequence) StringBuilderCache.release(sb3));
                spannableStringBuilder.setSpan(new StyleSpan(1), 0, spannableStringBuilder.length(), 33);
            }
            spannableStringBuilder.append((CharSequence) C1585130rF6.LJI(content, f));
            return spannableStringBuilder;
        }
        if (!(data instanceof IScreenMessage)) {
            return " ";
        }
        IScreenMessage iScreenMessage = (IScreenMessage) data;
        String content2 = iScreenMessage.getContent();
        ?? Release = content2;
        if (content2 == null) {
            Release = "";
        }
        if (iScreenMessage.getRenderSpan() != null) {
            Release = new SpannableStringBuilder(iScreenMessage.getRenderSpan());
            try {
                Iterator it2 = ArrayIteratorKt.iterator(Release.getSpans(0, Release.length(), ForegroundColorSpan.class));
                while (it2.hasNext()) {
                    Release.removeSpan((ForegroundColorSpan) it2.next());
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.li.int.bar.dan4", "gscrmecon2", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("DanmakuSpanStringHelper", e2.toString());
            }
            if (z) {
                Release.append(" ");
                Release.insert(0, "管理：", 0, 3);
                Release.insert(0, " ", 0, 1);
            }
        } else if (z) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(' ');
            sb4.append("管理：");
            sb4.append(iScreenMessage.getContent());
            sb4.append(' ');
            Release = StringBuilderCache.release(sb4);
        }
        SpannableString spannableStringLJI = C1585130rF6.LJI(Release, f);
        if (spannableStringLJI == null) {
            return "";
        }
        return spannableStringLJI;
    }
}
