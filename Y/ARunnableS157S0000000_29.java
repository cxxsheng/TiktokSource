package Y;

import com.ss.android.ugc.aweme.initializer.StorageManagerService;

/* loaded from: classes24.dex */
public class ARunnableS157S0000000_29 implements Runnable {
    public final int $t;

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
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public ARunnableS157S0000000_29(int i) {
        this.$t = i;
    }

    public static final void run$0(ARunnableS157S0000000_29 aRunnableS157S0000000_29) {
        StorageManagerService.LIZ().showStorageFullDialog();
    }

    public static final void run$1(ARunnableS157S0000000_29 aRunnableS157S0000000_29) {
        StorageManagerService.LIZ().showStorageFullDialog();
    }

    public static final void run$2(ARunnableS157S0000000_29 aRunnableS157S0000000_29) {
        StorageManagerService.LIZ().showStorageFullDialog();
    }

    public static final void run$3(ARunnableS157S0000000_29 aRunnableS157S0000000_29) {
        StorageManagerService.LIZ().showStorageFullDialog();
    }

    public static final void run$4(ARunnableS157S0000000_29 aRunnableS157S0000000_29) {
        StorageManagerService.LIZ().showStorageFullDialog();
    }

    public static final void run$5(ARunnableS157S0000000_29 aRunnableS157S0000000_29) {
        StorageManagerService.LIZ().showStorageFullDialog();
    }
}
