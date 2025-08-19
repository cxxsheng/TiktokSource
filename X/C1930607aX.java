package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.utils.VSMediaUIConfigHelper;
import com.bytedance.android.livesdk.lifecycle.ILifeCycleAware;
import com.bytedance.android.livesdk.utils.LiveBlurProcessor;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07aX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1930607aX implements InterfaceC18357070u, C07VH {
    @Override // X.InterfaceC18357070u
    public final void LJIL() {
    }

    @Override // X.InterfaceC18357070u
    public final boolean isSaas() {
        return false;
    }

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC18357070u
    public final List<Class<?>> getAllLiveActivity() {
        return ((IHostApp) ServiceManager.LJIIJ(IHostApp.class)).getAllLiveActivity();
    }

    @Override // X.InterfaceC18357070u
    public final String appId() {
        return String.valueOf(((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).appId());
    }

    @Override // X.InterfaceC18357070u
    public final String currentUserId() {
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        IUser currentUser;
        String idString;
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService == null || (interfaceC1485280oe3User = iUserService.user()) == null || (currentUser = interfaceC1485280oe3User.getCurrentUser()) == null || (idString = currentUser.getIdString()) == null) {
            return "0";
        }
        return idString;
    }

    @Override // X.InterfaceC18357070u
    public final Activity getTopActivity() {
        IHostApp iHostApp = (IHostApp) ServiceManager.getService(IHostApp.class);
        if (iHostApp != null) {
            return iHostApp.getTopActivity();
        }
        return null;
    }

    @Override // X.InterfaceC18357070u
    public final boolean LJIJ(DataCenter dataCenter) {
        return VSMediaUIConfigHelper.LIZJ(dataCenter);
    }

    @Override // X.InterfaceC18357070u
    public final void LJIIZILJ(boolean z) {
        ((C1486070ofK) TTLiveSDKContext.getHostService()).LJ().LJIIZILJ(true);
    }

    @Override // X.InterfaceC18357070u
    public final boolean LJIJI(Bundle enterExtra) {
        Intrinsics.checkNotNullParameter(enterExtra, "enterExtra");
        return C277990AoE.LIZJ(enterExtra);
    }

    @Override // X.InterfaceC18357070u
    public final void LJJII(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        new C280640AsV(activity);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0ZfE] */
    @Override // X.InterfaceC18357070u
    public final C909410ZfE LJJIIJZLJL(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new InterfaceC18398072j(context) { // from class: X.0ZfE
            public final C18496076d LIZ;

            @Override // X.InterfaceC18398072j
            public final C18496076d getView() {
                return this.LIZ;
            }

            {
                this.LIZ = new C18496076d(context);
            }

            @Override // X.InterfaceC18398072j
            public final void LIZIZ(float f) {
                C18496076d c18496076d = this.LIZ;
                c18496076d.d = f;
                HSImageView hSImageView = c18496076d.b;
                if (hSImageView != null) {
                    hSImageView.setAlpha(f);
                }
            }

            @Override // X.InterfaceC18398072j
            public final void LIZ(IImageModel iImageModel, int i, ImageView.ScaleType scaleType) {
                ScalingUtils.ScaleType CENTER_INSIDE;
                Intrinsics.checkNotNullParameter(scaleType, "scaleType");
                C18496076d c18496076d = this.LIZ;
                c18496076d.getClass();
                switch (C846060X0v.LIZ[scaleType.ordinal()]) {
                    case 1:
                        CENTER_INSIDE = ScalingUtils.ScaleType.FIT_XY;
                        Intrinsics.checkNotNullExpressionValue(CENTER_INSIDE, "FIT_XY");
                        break;
                    case 2:
                        CENTER_INSIDE = ScalingUtils.ScaleType.FIT_START;
                        Intrinsics.checkNotNullExpressionValue(CENTER_INSIDE, "FIT_START");
                        break;
                    case 3:
                        CENTER_INSIDE = ScalingUtils.ScaleType.FIT_CENTER;
                        Intrinsics.checkNotNullExpressionValue(CENTER_INSIDE, "FIT_CENTER");
                        break;
                    case 4:
                        CENTER_INSIDE = ScalingUtils.ScaleType.FIT_END;
                        Intrinsics.checkNotNullExpressionValue(CENTER_INSIDE, "FIT_END");
                        break;
                    case 5:
                        CENTER_INSIDE = ScalingUtils.ScaleType.CENTER;
                        Intrinsics.checkNotNullExpressionValue(CENTER_INSIDE, "CENTER");
                        break;
                    case 6:
                        CENTER_INSIDE = ScalingUtils.ScaleType.CENTER_CROP;
                        Intrinsics.checkNotNullExpressionValue(CENTER_INSIDE, "CENTER_CROP");
                        break;
                    case 7:
                        CENTER_INSIDE = ScalingUtils.ScaleType.CENTER_INSIDE;
                        Intrinsics.checkNotNullExpressionValue(CENTER_INSIDE, "CENTER_INSIDE");
                        break;
                    default:
                        CENTER_INSIDE = ScalingUtils.ScaleType.CENTER_CROP;
                        Intrinsics.checkNotNullExpressionValue(CENTER_INSIDE, "CENTER_CROP");
                        break;
                }
                c18496076d.c = 15;
                c18496076d.d = 1.0f;
                HSImageView hSImageView = c18496076d.a;
                if (hSImageView != null) {
                    ImageLoader.LJIILJJIL(hSImageView, iImageModel, null, hSImageView.getWidth(), hSImageView.getHeight(), new LiveBlurProcessor(c18496076d.c), null, false);
                    GenericDraweeHierarchy hierarchy = hSImageView.getHierarchy();
                    if (hierarchy != null) {
                        hierarchy.setActualImageScaleType(CENTER_INSIDE);
                    }
                }
                HSImageView hSImageView2 = c18496076d.b;
                if (hSImageView2 != null) {
                    ImageLoader.LJI(hSImageView2, iImageModel, hSImageView2.getWidth(), hSImageView2.getHeight());
                    GenericDraweeHierarchy hierarchy2 = hSImageView2.getHierarchy();
                    if (hierarchy2 != null) {
                        hierarchy2.setActualImageScaleType(CENTER_INSIDE);
                    }
                    if (i != 0) {
                        GenericDraweeHierarchy hierarchy3 = hSImageView2.getHierarchy();
                        if (hierarchy3 != null) {
                            hierarchy3.setPlaceholderImage(i, CENTER_INSIDE);
                        }
                        GenericDraweeHierarchy hierarchy4 = hSImageView2.getHierarchy();
                        if (hierarchy4 != null) {
                            hierarchy4.setFailureImage(i, CENTER_INSIDE);
                        }
                    }
                    hSImageView2.setAlpha(1.0f);
                }
            }
        };
    }

    @Override // X.InterfaceC18357070u
    public final void LJJIIZI(FragmentActivity fragmentActivity) {
        if (fragmentActivity != null) {
            C050E.LIZ = new WeakReference<>(fragmentActivity);
        }
    }

    @Override // X.InterfaceC18357070u
    public final void registerLiveLifeCycleListener(InterfaceC1269100j1N interfaceC1269100j1N) {
        IHostApp iHostApp = (IHostApp) ServiceManager.getService(IHostApp.class);
        if (iHostApp != null) {
            iHostApp.registerLiveLifeCycleListener(interfaceC1269100j1N);
        }
    }

    @Override // X.InterfaceC18357070u
    public final void LJIJJ(long j) {
        String strValueOf;
        if (j > 0) {
            strValueOf = String.valueOf(j);
        } else {
            strValueOf = null;
        }
        ILifeCycleAware iLifeCycleAware = (ILifeCycleAware) ServiceManager.getService(ILifeCycleAware.class);
        if (iLifeCycleAware != null) {
            if (strValueOf == null) {
                strValueOf = "unknown";
            }
            iLifeCycleAware.onEndSession(strValueOf);
        }
    }

    @Override // X.InterfaceC18357070u
    public final void LJJIIZ(DataCenter dataCenter) {
        InterfaceC1485280oe3 interfaceC1485280oe3LJIIIIZZ;
        C04QB hostService = TTLiveSDKContext.getHostService();
        if (hostService != null) {
            interfaceC1485280oe3LJIIIIZZ = ((C1486070ofK) hostService).LJIIIIZZ();
        } else {
            interfaceC1485280oe3LJIIIIZZ = null;
        }
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_user_center", interfaceC1485280oe3LJIIIIZZ);
        }
    }

    @Override // X.InterfaceC18357070u
    public final void LJJI(Bundle bundle, DataCenter dataCenter) {
        C276910AmU.LIZIZ(bundle, dataCenter);
    }

    @Override // X.InterfaceC18357070u
    public final void LJJIIJ(Bundle bundle, Bundle bundle2) {
        C276910AmU.LIZ(bundle, bundle2);
    }

    @Override // X.InterfaceC18357070u
    public final DataCenter LJJIFFI(long j, DataCenter dataCenter) {
        InterfaceC1162704Zy<RecyclableWidgetManager> interfaceC1162704ZySn1;
        RecyclableWidgetManager value;
        RoomContext.R9.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ != null && (interfaceC1162704ZySn1 = roomContextLIZ.sn1()) != null && (value = interfaceC1162704ZySn1.getValue()) != null) {
            return value.dataCenter;
        }
        return null;
    }

    @Override // X.InterfaceC18357070u
    public final void LJJ(Context context, String str, String str2) {
        if (C1930707aY.LIZ.getValue().booleanValue() && context != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enterFromMerge=");
            sb.append(str);
            sb.append(" enterMethod=");
            sb.append(str2);
            C288880BDv.LIZ(context, StringBuilderCache.release(sb));
        }
    }
}
