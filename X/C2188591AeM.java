package X;

import android.os.Message;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.profile.model.AvatarUri;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AeM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2188591AeM extends C1363370lTQ implements WeakHandler.IHandler {
    public PageContext e;
    public boolean f;
    public InterfaceC539640KzH i;
    public final MutableLiveData<AvatarUri> c = new MutableLiveData<>();
    public final MutableLiveData<String> d = new MutableLiveData<>();
    public final MutableLiveData<Boolean> g = new MutableLiveData<>();
    public final MutableLiveData<Boolean> h = new MutableLiveData<>();

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Object obj = msg.obj;
        if (obj instanceof Exception) {
            this.g.postValue(Boolean.FALSE);
            this.d.postValue(AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f11604d));
        } else {
            if (!(obj instanceof AvatarUri)) {
                return;
            }
            LiveData liveData = this.c;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.model.AvatarUri");
            liveData.postValue(obj);
        }
    }
}
