package X;

import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.interactivity.api.base.utils.InteractivityOpt;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06oc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1763106oc implements Observer<KVData> {
    public final Context a;
    public final IRoom b;
    public final FrameLayout c;
    public final C1627510sLS d;
    public final DataCenter e;
    public HSImageView f;
    public HSImageView g;
    public CompositeDisposable h;
    public final int i;
    public final int j;

    public final IBaseUser LIZ() {
        DataCenter dataCenter = this.e;
        if (dataCenter == null) {
            return null;
        }
        return (IBaseUser) dataCenter.get("data_user_in_room", (String) null);
    }

    public final void LIZIZ() {
        boolean z;
        HashMap map = new HashMap();
        IBaseUser iBaseUserLIZ = LIZ();
        if (iBaseUserLIZ != null && iBaseUserLIZ.isMysteryMan()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            map.put("my_live_status", "mystery_man");
        } else {
            map.put("my_live_status", "head_portrait");
        }
        MiddlewareLiveLogger.inst().sendLog("livesdk_my_live_button_click", map, IRoom.class, C274780Aj3.class);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        IBaseUser iBaseUserLIZ;
        InterfaceC1703006ev border;
        IImageModel iImageModelLIZJ;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCQ0;
        boolean z;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCQ02;
        KVData kVData = (KVData) obj;
        IImageModel avatarThumb = null;
        if (kVData != null) {
            key = kVData.getKey();
        } else {
            key = null;
        }
        if (Intrinsics.areEqual("data_user_in_room", key) && this.f != null && this.g != null) {
            UIUtils.setViewVisibility(this.c, 0);
            HSImageView hSImageView = this.f;
            IBaseUser iBaseUserLIZ2 = LIZ();
            if (iBaseUserLIZ2 != null) {
                avatarThumb = iBaseUserLIZ2.getAvatarThumb();
            }
            int i = this.i;
            ImageLoader.LIZ(hSImageView, avatarThumb, i, i);
            IBaseUser iBaseUserLIZ3 = LIZ();
            if ((iBaseUserLIZ3 == null || !iBaseUserLIZ3.isMysteryMan() || C1575420qzR.LIZIZ) && (iBaseUserLIZ = LIZ()) != null && (border = iBaseUserLIZ.getBorder()) != null) {
                C0AXZ c0axz = (C0AXZ) border;
                C1604960rl5 c1604960rl5 = (C1604960rl5) C1635900sYz.LIZ().getDressData(c0axz.LIZIZ(), 1, "myLive");
                if ((c1604960rl5 != null && (iImageModelLIZJ = c1604960rl5.LIZ) != null) || (iImageModelLIZJ = c0axz.LIZJ()) != null) {
                    HSImageView hSImageView2 = this.g;
                    int i2 = this.j;
                    ImageLoader.LIZ(hSImageView2, iImageModelLIZJ, i2, i2);
                }
            }
            ALogger.i("MyLive", "bind userInRoom User data");
            InterfaceC1583400rCJ interfaceC1583400rCJLIZ = C1674706aM.LIZ(this.e, this.d);
            if (interfaceC1583400rCJLIZ != null && (interfaceC1162204ZtCQ0 = interfaceC1583400rCJLIZ.CQ0()) != null && !interfaceC1162204ZtCQ0.getValue().booleanValue()) {
                HashMap map = new HashMap();
                IBaseUser iBaseUserLIZ4 = LIZ();
                if (iBaseUserLIZ4 != null && iBaseUserLIZ4.isMysteryMan()) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    map.put("my_live_status", "mystery_man");
                } else {
                    map.put("my_live_status", "head_portrait");
                }
                MiddlewareLiveLogger.inst().sendLog("livesdk_my_live_button_show", map, IRoom.class, C274780Aj3.class);
                InterfaceC1583400rCJ interfaceC1583400rCJLIZ2 = C1674706aM.LIZ(this.e, this.d);
                if (interfaceC1583400rCJLIZ2 != null && (interfaceC1162204ZtCQ02 = interfaceC1583400rCJLIZ2.CQ0()) != null) {
                    interfaceC1162204ZtCQ02.setValue(Boolean.TRUE);
                }
            }
            IBaseUser iBaseUserLIZ5 = LIZ();
            if (iBaseUserLIZ5 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.c, new ACListenerS16S0200000_2(iBaseUserLIZ5, this, 1282));
            }
        }
    }

    public C1763106oc(Context context, IRoom room, FrameLayout myLiveContainer, C1627510sLS c1627510sLS, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(myLiveContainer, "myLiveContainer");
        this.a = context;
        this.b = room;
        this.c = myLiveContainer;
        this.d = c1627510sLS;
        this.e = dataCenter;
        this.i = InteractivityOpt.LIZ(32.0f);
        this.j = InteractivityOpt.LIZ(40.0f);
    }
}
