package X;

import Y.ARunnableS167S0000000_45;
import com.bytedance.bdlocation.callback.ISceneStatusCallback;
import com.bytedance.bdlocation.thread.AppExecutors;

/* renamed from: X.1A00, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A00 {
    public static final C21763719zk LIZ = new ISceneStatusCallback() { // from class: X.19zk
        @Override // com.bytedance.bdlocation.callback.ISceneStatusCallback
        public final void onChanged() {
            AppExecutors.getInstance().networkIO().execute(new ARunnableS167S0000000_45(8));
        }
    };
}
