package Y;

import X.C1893270zG6;
import X.RunnableC1893250zG4;
import X.RunnableC1893260zG5;
import bolts.Continuation;
import bolts.Task;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.im.sdk.utils.ImageSaveHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;

/* loaded from: classes32.dex */
public class AContinuationS99S0101000_37 implements Continuation {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            default:
                return null;
        }
    }

    public static final Object then$0(AContinuationS99S0101000_37 aContinuationS99S0101000_37, Task task) {
        ImageSaveHelper.SaveImageListener saveImageListener = (ImageSaveHelper.SaveImageListener) aContinuationS99S0101000_37.l0;
        int i = aContinuationS99S0101000_37.i1;
        if (((Boolean) task.getResult()).booleanValue()) {
            C1893270zG6 c1893270zG6 = new C1893270zG6(i, 0, 1, 1);
            String str = ImageSaveHelper.LIZ;
            Worker.postMain(new RunnableC1893250zG4(saveImageListener, c1893270zG6));
            IMLog.i("ImageSaveHelper", "bitmap is not null, and save success");
            return null;
        }
        C1893270zG6 c1893270zG62 = new C1893270zG6(i, 0, 1, 0);
        String str2 = ImageSaveHelper.LIZ;
        Worker.postMain(new RunnableC1893260zG5(saveImageListener, c1893270zG62));
        IMLog.i("ImageSaveHelper", "bitmap is not null， but save failure");
        return null;
    }

    public static final Object then$1(AContinuationS99S0101000_37 aContinuationS99S0101000_37, Task task) {
        ImageSaveHelper.SaveImageListener saveImageListener = (ImageSaveHelper.SaveImageListener) aContinuationS99S0101000_37.l0;
        int i = aContinuationS99S0101000_37.i1;
        if (((Boolean) task.getResult()).booleanValue()) {
            C1893270zG6 c1893270zG6 = new C1893270zG6(i, 1, -1, -1);
            String str = ImageSaveHelper.LIZ;
            Worker.postMain(new RunnableC1893250zG4(saveImageListener, c1893270zG6));
            IMLog.i("ImageSaveHelper", "get image from disk success, and save success");
            return null;
        }
        C1893270zG6 c1893270zG62 = new C1893270zG6(i, 0, -1, -1);
        String str2 = ImageSaveHelper.LIZ;
        Worker.postMain(new RunnableC1893260zG5(saveImageListener, c1893270zG62));
        IMLog.i("ImageSaveHelper", "get image from disk success, and save failure");
        return null;
    }

    public AContinuationS99S0101000_37(ImageSaveHelper.SaveImageListener saveImageListener, int i, int i2) {
        this.$t = i2;
        this.l0 = saveImageListener;
        this.i1 = i;
    }
}
