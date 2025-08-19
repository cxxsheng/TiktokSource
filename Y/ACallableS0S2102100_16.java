package Y;

import X.C705360Ret;
import com.ss.android.ugc.aweme.shortvideo.model.ExtraEffectFrameItem;
import com.ss.android.ugc.aweme.shortvideo.model.ExtractFramesModel;
import com.ss.android.ugc.aweme.shortvideo.model.FrameItem;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* loaded from: classes9.dex */
public class ACallableS0S2102100_16 implements Callable {
    public final int $t;
    public int i3;
    public int i4;
    public long j5;
    public Object l2;
    public String s0;
    public String s1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS0S2102100_16 aCallableS0S2102100_16) {
        ExtractFramesModel extractFramesModel = ((C705360Ret) aCallableS0S2102100_16.l2).LJIIZILJ;
        FrameItem frameItem = new FrameItem(aCallableS0S2102100_16.s0, 1, -1, false, null, null);
        frameItem.setTimeStamp(aCallableS0S2102100_16.j5);
        extractFramesModel.addFrameAtLastSegment(frameItem);
        ((C705360Ret) aCallableS0S2102100_16.l2).LJIIZILJ.setFirstFrameWithEffect(new ExtraEffectFrameItem(aCallableS0S2102100_16.s1, aCallableS0S2102100_16.i3, aCallableS0S2102100_16.i4, 1));
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS0S2102100_16 aCallableS0S2102100_16) {
        ((C705360Ret) aCallableS0S2102100_16.l2).LJIIZILJ.clearFramesAtLastSegment();
        ExtractFramesModel extractFramesModel = ((C705360Ret) aCallableS0S2102100_16.l2).LJIIZILJ;
        FrameItem frameItem = new FrameItem(aCallableS0S2102100_16.s0, 1, -1, false, null, null);
        frameItem.setTimeStamp(aCallableS0S2102100_16.j5);
        extractFramesModel.addFrameAtLastSegment(frameItem);
        ((C705360Ret) aCallableS0S2102100_16.l2).LJIIZILJ.setFirstFrameWithEffect(new ExtraEffectFrameItem(aCallableS0S2102100_16.s1, aCallableS0S2102100_16.i3, aCallableS0S2102100_16.i4, 1));
        return Unit.INSTANCE;
    }

    public ACallableS0S2102100_16(C705360Ret c705360Ret, String str, String str2, int i, int i2, long j, int i3) {
        this.$t = i3;
        this.l2 = c705360Ret;
        this.s0 = str;
        this.s1 = str2;
        this.i3 = i;
        this.i4 = i2;
        this.j5 = j;
    }
}
