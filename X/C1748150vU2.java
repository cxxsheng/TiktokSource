package X;

import Y.AConsumerS121S0100000_34;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.abtest.IMBubbleResourceManagerConfig;
import com.ss.android.ugc.aweme.im.business.chatbgandbubble.bubble.ChatBubbleDetailResponseParams;
import com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ChatThemeNetApi;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS26S2200000_34;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vU2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1748150vU2 {
    public static final ConcurrentHashMap<String, Long> LIZJ = new ConcurrentHashMap<>();
    public final InterfaceC1748220vU9 LIZ;
    public final long LIZIZ;

    public C1748150vU2(InterfaceC1748220vU9 interfaceC1748220vU9) {
        long jLongValue;
        Long lLIZ;
        this.LIZ = interfaceC1748220vU9;
        C389701Wq c389701WqLIZIZ = ((C425601eN) IMBubbleResourceManagerConfig.LIZIZ.getValue()).LIZIZ();
        if (c389701WqLIZIZ != null && (lLIZ = c389701WqLIZIZ.LIZ()) != null) {
            jLongValue = lLIZ.longValue();
        } else {
            jLongValue = 5;
        }
        this.LIZIZ = jLongValue * 1000;
    }

    public final void LIZ(final String bubbleId, final String source, final boolean z) {
        Intrinsics.checkNotNullParameter(bubbleId, "bubbleId");
        Intrinsics.checkNotNullParameter(source, "source");
        long jLIZ = C581710Mkw.LIZ();
        ConcurrentHashMap<String, Long> concurrentHashMap = LIZJ;
        Long l = concurrentHashMap.get(bubbleId);
        if (l != null && jLIZ - l.longValue() < this.LIZIZ) {
            IMModuleTag iMModuleTag = IMModuleTag.CHAT_BUBBLE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Request for bubbleId ");
            sb.append(bubbleId);
            sb.append(" is too frequent, skipped.");
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            InterfaceC1748220vU9 interfaceC1748220vU9 = this.LIZ;
            if (interfaceC1748220vU9 != null) {
                interfaceC1748220vU9.LIZ("request too frequent");
                return;
            }
            return;
        }
        concurrentHashMap.put(bubbleId, Long.valueOf(jLIZ));
        final C1744330vNs c1744330vNs = new C1744330vNs();
        c1744330vNs.LIZIZ = System.currentTimeMillis();
        ChatThemeNetApi.LIZ.getClass();
        ChatThemeNetApi.Companion.LIZ().fetchBubbleDetailInfo(bubbleId, true).observeOn(AndroidSchedulers.mainThread()).subscribeOn(ImThreadManager.LIZLLL()).subscribe(new AConsumerS121S0100000_34(new Function1<ChatBubbleDetailResponseParams, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.chatbgandbubble.bubble.ChatBubbleNetFetcher$getBubbleDetailInfo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Removed duplicated region for block: B:100:0x01d7  */
            /* JADX WARN: Removed duplicated region for block: B:102:0x00ef A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:112:0x01e8 A[SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:116:0x01e8 A[SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:48:0x00e5  */
            /* JADX WARN: Removed duplicated region for block: B:55:0x010e A[Catch: Exception -> 0x0190, TryCatch #0 {Exception -> 0x0190, blocks: (B:52:0x00ef, B:53:0x00ff, B:55:0x010e, B:57:0x011f, B:58:0x012e, B:60:0x0134, B:62:0x013a, B:64:0x0140), top: B:102:0x00ef }] */
            /* JADX WARN: Removed duplicated region for block: B:57:0x011f A[Catch: Exception -> 0x0190, TryCatch #0 {Exception -> 0x0190, blocks: (B:52:0x00ef, B:53:0x00ff, B:55:0x010e, B:57:0x011f, B:58:0x012e, B:60:0x0134, B:62:0x013a, B:64:0x0140), top: B:102:0x00ef }] */
            /* JADX WARN: Removed duplicated region for block: B:65:0x0148  */
            /* JADX WARN: Removed duplicated region for block: B:70:0x0152 A[Catch: Exception -> 0x018e, TRY_ENTER, TryCatch #1 {Exception -> 0x018e, blocks: (B:67:0x014a, B:70:0x0152, B:71:0x015b, B:73:0x0161, B:75:0x0167, B:79:0x0172), top: B:104:0x014a }] */
            /* JADX WARN: Removed duplicated region for block: B:80:0x0175  */
            /* JADX WARN: Removed duplicated region for block: B:84:0x017d A[Catch: Exception -> 0x01aa, TryCatch #2 {Exception -> 0x01aa, blocks: (B:78:0x016e, B:82:0x0177, B:84:0x017d, B:85:0x0186, B:87:0x018a), top: B:106:0x016e }] */
            /* JADX WARN: Removed duplicated region for block: B:87:0x018a A[Catch: Exception -> 0x01aa, TRY_LEAVE, TryCatch #2 {Exception -> 0x01aa, blocks: (B:78:0x016e, B:82:0x0177, B:84:0x017d, B:85:0x0186, B:87:0x018a), top: B:106:0x016e }] */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.ss.android.ugc.aweme.im.business.chatbgandbubble.bubble.ChatBubbleDetailResponseParams r15) {
                /*
                    Method dump skipped, instructions count: 491
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chatbgandbubble.bubble.ChatBubbleNetFetcher$getBubbleDetailInfo$1.invoke(java.lang.Object):java.lang.Object");
            }
        }, 69), new AConsumerS121S0100000_34(new ALambdaS26S2200000_34(c1744330vNs, this, source, bubbleId, 2), 69));
    }
}
