package X;

import Y.ACallableS411S0100000_24;
import Y.ARunnableS360S0100000_24;
import android.text.TextUtils;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.views.MentionTextView;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0drp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1070980drp {
    public static List<TextExtraStruct> LIZLLL(Aweme aweme) {
        if (aweme.getTextExtra() != null && aweme.getTextExtra().size() > 0) {
            for (TextExtraStruct textExtraStruct : aweme.getTextExtra()) {
                if (textExtraStruct != null) {
                    if (textExtraStruct.getStart() < 0) {
                        textExtraStruct.setStart(0);
                    }
                    if (textExtraStruct.getEnd() > aweme.getDesc().length()) {
                        textExtraStruct.setEnd(aweme.getDesc().length());
                    }
                }
            }
        }
        return aweme.getTextExtra();
    }

    public static ArrayList LIZ(int i, List list) {
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                TextExtraStruct textExtraStruct = (TextExtraStruct) it.next();
                if (textExtraStruct.getType() != 2 || i < 0 || textExtraStruct.getEnd() <= i) {
                    arrayList.add(textExtraStruct.m943clone());
                }
            }
        }
        return arrayList;
    }

    public static CharSequence LIZIZ(Aweme aweme, MentionTextView mentionTextView, C1070990drq c1070990drq) {
        Aweme forwardItem = aweme.getForwardItem();
        String desc = aweme.getDesc();
        if (desc == null) {
            desc = "";
        }
        if (!CollectionUtils.isEmpty(aweme.getTextExtra())) {
            Iterator<TextExtraStruct> it = aweme.getTextExtra().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (it.next().getType() == 4) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(desc);
                    sb.append("[表情]");
                    desc = StringBuilderCache.release(sb);
                    break;
                }
            }
        }
        if (forwardItem == null || forwardItem.getAuthor() == null || ("null".equals(forwardItem.getAuthor().getNickname()) && forwardItem.getAuthor().getUid() == null)) {
            return desc;
        }
        CharSequence charSequenceConvertToEmojiSpan = EmojiViewHelper.convertToEmojiSpan(mentionTextView.getContext(), desc, mentionTextView.getLineHeight());
        if (ThreadMethodProxy.currentThread() == ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            mentionTextView.setBreakStrategy(0);
        } else {
            Task.call(new ACallableS411S0100000_24(mentionTextView, 20), Task.UI_THREAD_EXECUTOR);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("@");
        sb2.append(forwardItem.getAuthor().getNickname());
        String strRelease = StringBuilderCache.release(sb2);
        c1070990drq.LIZ = charSequenceConvertToEmojiSpan.length();
        int length = charSequenceConvertToEmojiSpan.length() + 4;
        c1070990drq.LIZJ = length;
        int length2 = length + strRelease.length();
        c1070990drq.LIZLLL = length2;
        c1070990drq.LIZIZ = length2 + 2;
        if (TextUtils.isEmpty(forwardItem.getDesc())) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append((Object) charSequenceConvertToEmojiSpan);
            sb3.append(" // ");
            sb3.append(strRelease);
            return StringBuilderCache.release(sb3);
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append((Object) charSequenceConvertToEmojiSpan);
        sb4.append(" // ");
        sb4.append(strRelease);
        sb4.append(": ");
        sb4.append(forwardItem.getDesc());
        return StringBuilderCache.release(sb4);
    }

    public static List LIZJ(Aweme aweme, C1070990drq c1070990drq, MentionTextView mentionTextView) {
        int length;
        if (c1070990drq == null) {
            return LIZLLL(aweme);
        }
        ArrayList arrayList = new ArrayList();
        if (aweme.getTextExtra() != null && !aweme.getTextExtra().isEmpty()) {
            List<TextExtraStruct> textExtra = aweme.getTextExtra();
            if (aweme.getDesc() == null) {
                length = 0;
            } else {
                length = aweme.getDesc().length();
            }
            arrayList.addAll(LIZ(length, textExtra));
        }
        if (arrayList.size() > 0) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                TextExtraStruct textExtraStruct = (TextExtraStruct) it.next();
                if (textExtraStruct != null && textExtraStruct.getStart() <= c1070990drq.LIZ) {
                    if (textExtraStruct.getStart() < 0) {
                        textExtraStruct.setStart(0);
                    }
                    int end = textExtraStruct.getEnd();
                    int i = c1070990drq.LIZ;
                    if (end > i) {
                        textExtraStruct.setEnd(i);
                    }
                }
            }
        }
        Aweme forwardItem = aweme.getForwardItem();
        if (forwardItem != null && forwardItem.getAuthor() != null) {
            TextExtraStruct textExtraStruct2 = new TextExtraStruct();
            textExtraStruct2.setStart(c1070990drq.LIZJ);
            textExtraStruct2.setEnd(c1070990drq.LIZLLL);
            textExtraStruct2.setUserId(forwardItem.getAuthorUid());
            textExtraStruct2.setSecUid(forwardItem.getSecAuthorUid());
            textExtraStruct2.setType(65287);
            arrayList.add(textExtraStruct2);
            int i2 = c1070990drq.LIZIZ;
            List<TextExtraStruct> textExtra2 = forwardItem.getTextExtra();
            int length2 = ((String) LIZIZ(aweme, mentionTextView, c1070990drq)).length();
            if (i2 >= 0 && !CollectionUtils.isEmpty(textExtra2)) {
                Iterator it2 = LIZ(-1, textExtra2).iterator();
                while (it2.hasNext()) {
                    TextExtraStruct textExtraStruct3 = (TextExtraStruct) it2.next();
                    if (textExtraStruct3 != null) {
                        textExtraStruct3.setStart(textExtraStruct3.getStart() + i2);
                        textExtraStruct3.setEnd(textExtraStruct3.getEnd() + i2);
                        if (textExtraStruct3.getEnd() <= length2) {
                            arrayList.add(textExtraStruct3);
                        }
                    }
                }
            }
            QExecutor.INSTANCE.main().post(new ARunnableS360S0100000_24(mentionTextView, 6));
        }
        return arrayList;
    }
}
