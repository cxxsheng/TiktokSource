package Y;

import X.C705360Ret;
import com.ss.android.ugc.aweme.shortvideo.model.ExtractFramesModel;
import com.ss.android.ugc.aweme.shortvideo.model.FrameItem;
import java.util.concurrent.Callable;

/* loaded from: classes9.dex */
public class ACallableS1S1101100_16 implements Callable {
    public final int $t;
    public int i2;
    public long j3;
    public Object l1;
    public String s0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS1S1101100_16 aCallableS1S1101100_16) {
        if (aCallableS1S1101100_16.i2 == 0) {
            ExtractFramesModel extractFramesModel = ((C705360Ret) aCallableS1S1101100_16.l1).LJIIZILJ;
            FrameItem frameItem = new FrameItem(aCallableS1S1101100_16.s0, 1, -1, false, null, null);
            frameItem.setTimeStamp(aCallableS1S1101100_16.j3);
            extractFramesModel.addFrameAtLastSegment(frameItem);
            return null;
        }
        return null;
    }

    public static final Object call$2(ACallableS1S1101100_16 aCallableS1S1101100_16) {
        if (aCallableS1S1101100_16.i2 == 0) {
            ExtractFramesModel extractFramesModel = ((C705360Ret) aCallableS1S1101100_16.l1).LJIIZILJ;
            FrameItem frameItem = new FrameItem(aCallableS1S1101100_16.s0, 1, -1, false, null, null);
            frameItem.setTimeStamp(aCallableS1S1101100_16.j3);
            extractFramesModel.addFrameAtLastSegment(frameItem);
            return null;
        }
        return null;
    }

    public static final Object call$1(ACallableS1S1101100_16 aCallableS1S1101100_16) {
        if (aCallableS1S1101100_16.i2 == 0) {
            ((C705360Ret) aCallableS1S1101100_16.l1).LJIIZILJ.clearFramesAtLastSegment();
            ExtractFramesModel extractFramesModel = ((C705360Ret) aCallableS1S1101100_16.l1).LJIIZILJ;
            FrameItem frameItem = new FrameItem(aCallableS1S1101100_16.s0, 1, -1, false, null, null);
            frameItem.setTimeStamp(aCallableS1S1101100_16.j3);
            extractFramesModel.addFrameAtLastSegment(frameItem);
            return null;
        }
        return null;
    }

    public ACallableS1S1101100_16(int i, C705360Ret c705360Ret, String str, long j, int i2) {
        this.$t = i2;
        this.i2 = i;
        this.l1 = c705360Ret;
        this.s0 = str;
        this.j3 = j;
    }
}
