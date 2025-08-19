package Y;

import X.C13TB;
import X.C13TE;
import X.C13ZI;
import X.InterfaceC791210Uu4;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.player.sdk.impl.SimplifyPlayerImpl;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import java.util.List;

/* loaded from: classes36.dex */
public class ARunnableS43S1200000_40 implements Runnable {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
            case 7:
                run$7(this);
                break;
            case 8:
                run$8(this);
                break;
            case 9:
                run$9(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS43S1200000_40 aRunnableS43S1200000_40) {
        SimplifyPlayerImpl simplifyPlayerImpl = (SimplifyPlayerImpl) aRunnableS43S1200000_40.l1;
        String str = aRunnableS43S1200000_40.s0;
        PlayerEvent playerEvent = (PlayerEvent) aRunnableS43S1200000_40.l2;
        simplifyPlayerImpl.C.onResumePlay(str);
        simplifyPlayerImpl.C.onResumePlay(str, playerEvent);
    }

    public static final void run$1(ARunnableS43S1200000_40 aRunnableS43S1200000_40) {
        SimplifyPlayerImpl simplifyPlayerImpl = (SimplifyPlayerImpl) aRunnableS43S1200000_40.l1;
        String str = aRunnableS43S1200000_40.s0;
        PlayerEvent playerEvent = (PlayerEvent) aRunnableS43S1200000_40.l2;
        simplifyPlayerImpl.C.onResumePlay(str);
        simplifyPlayerImpl.C.onResumePlay(str, playerEvent);
    }

    public static final void run$2(ARunnableS43S1200000_40 aRunnableS43S1200000_40) {
        C13ZI c13zi = (C13ZI) aRunnableS43S1200000_40.l1;
        String str = aRunnableS43S1200000_40.s0;
        PlayerEvent playerEvent = (PlayerEvent) aRunnableS43S1200000_40.l2;
        c13zi.LIZ.C.onPlaying(str);
        c13zi.LIZ.C.onPlaying(str, playerEvent);
    }

    public static final void run$5(ARunnableS43S1200000_40 aRunnableS43S1200000_40) {
        SimplifyPlayerImpl simplifyPlayerImpl = (SimplifyPlayerImpl) aRunnableS43S1200000_40.l1;
        String str = aRunnableS43S1200000_40.s0;
        PlayerEvent playerEvent = (PlayerEvent) aRunnableS43S1200000_40.l2;
        simplifyPlayerImpl.C.onDecoderBuffering(false);
        simplifyPlayerImpl.C.onDecoderBuffering(str, false);
        simplifyPlayerImpl.C.onDecoderBuffering(str, false, playerEvent);
    }

    public static final void run$6(ARunnableS43S1200000_40 aRunnableS43S1200000_40) {
        SimplifyPlayerImpl simplifyPlayerImpl = (SimplifyPlayerImpl) aRunnableS43S1200000_40.l1;
        String str = aRunnableS43S1200000_40.s0;
        PlayerEvent playerEvent = (PlayerEvent) aRunnableS43S1200000_40.l2;
        simplifyPlayerImpl.C.onDecoderBuffering(true);
        simplifyPlayerImpl.C.onDecoderBuffering(str, true);
        simplifyPlayerImpl.C.onDecoderBuffering(str, true, playerEvent);
    }

    public static final void run$7(ARunnableS43S1200000_40 aRunnableS43S1200000_40) {
        C13ZI c13zi = (C13ZI) aRunnableS43S1200000_40.l1;
        String str = aRunnableS43S1200000_40.s0;
        PlayerEvent playerEvent = (PlayerEvent) aRunnableS43S1200000_40.l2;
        c13zi.LIZ.C.onPlayCompletedFirstTime(str);
        c13zi.LIZ.C.onPlayCompletedFirstTime(str, playerEvent);
    }

    public static final void run$8(ARunnableS43S1200000_40 aRunnableS43S1200000_40) {
        C13ZI c13zi = (C13ZI) aRunnableS43S1200000_40.l1;
        c13zi.LIZ.C.onMaskInfoCallback(aRunnableS43S1200000_40.s0, (BarrageMaskData) aRunnableS43S1200000_40.l2);
    }

    public static final void run$3(ARunnableS43S1200000_40 aRunnableS43S1200000_40) {
        C13ZI c13zi = (C13ZI) aRunnableS43S1200000_40.l1;
        String str = aRunnableS43S1200000_40.s0;
        PlayerEvent playerEvent = (PlayerEvent) aRunnableS43S1200000_40.l2;
        c13zi.getClass();
        SystemClock.elapsedRealtime();
        c13zi.LIZ.C.onBuffering(true);
        c13zi.LIZ.C.onBuffering(str, true);
        c13zi.LIZ.C.onBuffering(str, true, playerEvent);
    }

    public static final void run$4(ARunnableS43S1200000_40 aRunnableS43S1200000_40) {
        C13ZI c13zi = (C13ZI) aRunnableS43S1200000_40.l1;
        String str = aRunnableS43S1200000_40.s0;
        PlayerEvent playerEvent = (PlayerEvent) aRunnableS43S1200000_40.l2;
        c13zi.getClass();
        SystemClock.elapsedRealtime();
        c13zi.LIZ.C.onBuffering(false);
        c13zi.LIZ.C.onBuffering(str, false);
        c13zi.LIZ.C.onBuffering(str, false, playerEvent);
    }

    public static final void run$9(ARunnableS43S1200000_40 aRunnableS43S1200000_40) {
        C13TE c13te;
        C13TB c13tb = (C13TB) aRunnableS43S1200000_40.l1;
        String str = aRunnableS43S1200000_40.s0;
        final List list = (List) aRunnableS43S1200000_40.l2;
        C13TE c13te2 = c13tb.LJFF;
        if (c13te2 != null) {
            c13te2.LJJIJ(str);
        }
        InterfaceC791210Uu4<String> interfaceC791210Uu4 = new InterfaceC791210Uu4() { // from class: X.0Uu3
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                String str2;
                boolean z;
                List list2 = list;
                String str3 = (String) obj;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getNativeMediaList : ");
                if (str3 == null) {
                    str2 = "null";
                } else {
                    str2 = str3;
                }
                sb.append(str2);
                C20101313eC.LIZ("PMOperate_SM", StringBuilderCache.release(sb));
                if (!TextUtils.isEmpty(str3)) {
                    String[] strArrSplit = str3.split(";");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("submitList ================== approximate result: ");
                    if (strArrSplit.length == list2.size()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    sb2.append(z);
                    C20101313eC.LIZ("PMOperate_SM", StringBuilderCache.release(sb2));
                    return;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("submitList ================== approximate result: ");
                sb3.append(list2.isEmpty());
                C20101313eC.LIZ("PMOperate_SM", StringBuilderCache.release(sb3));
            }
        };
        if (!TextUtils.isEmpty(str) && (c13te = c13tb.LJFF) != null) {
            c13te.LJJIJIL(str, interfaceC791210Uu4);
        }
    }

    public ARunnableS43S1200000_40(Object obj, String str, Object obj2, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
        this.l2 = obj2;
    }

    public ARunnableS43S1200000_40(C13ZI c13zi, String str, PlayerEvent playerEvent, boolean z, int i) {
        this.$t = i;
        this.l1 = c13zi;
        this.s0 = str;
        this.l2 = playerEvent;
    }
}
