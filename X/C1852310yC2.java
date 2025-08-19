package X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.abtest.IMFixFetchUserANRSetting;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BaseInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.IconInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo;
import com.ss.android.ugc.aweme.im.sdk.setting.IMLiveStaticBorderExp;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.vh.component.SkylightVHComponent;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.message2.onlinelist.TopOnlineFolderApi;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.rips.DI;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0yC2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1852310yC2 extends SkylightVHComponent<C1852040yBb> implements InterfaceC1852980yD7 {
    @Override // X.AbstractC1852350yC6
    public final boolean LJJLL(C0BII c0bii) {
        return true;
    }

    @Override // X.AbstractC1852350yC6
    public final /* bridge */ /* synthetic */ InterfaceC1852290yC0 LJJZ(C0BII c0bii) {
        return null;
    }

    @Override // X.InterfaceC1852980yD7
    public final boolean LJJIJL() {
        return IMLiveStaticBorderExp.LIZ();
    }

    @Override // X.InterfaceC1852980yD7
    public final boolean LJIILIIL() {
        InjectionAware injectionAware;
        TopOnlineFolderApi topOnlineFolderApi;
        Boolean boolIsFold;
        InterfaceC1852320yC3 interfaceC1852320yC3 = this.LJI;
        if (interfaceC1852320yC3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("outerProvider");
            interfaceC1852320yC3 = null;
        }
        DI diLLLFF = interfaceC1852320yC3.LLLFF();
        if ((diLLLFF instanceof DI) && diLLLFF != null && (injectionAware = diLLLFF.getInjectionAware()) != null && (topOnlineFolderApi = (TopOnlineFolderApi) injectionAware.LJ(TopOnlineFolderApi.class, null)) != null && (boolIsFold = topOnlineFolderApi.isFold()) != null) {
            return boolIsFold.booleanValue();
        }
        return false;
    }

    @Override // X.InterfaceC1852980yD7
    public final LifecycleOwner getLifeCycleOwner() {
        if (!C01G4.LIZ(12)) {
            return null;
        }
        InterfaceC1852320yC3 interfaceC1852320yC3 = this.LJI;
        if (interfaceC1852320yC3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("outerProvider");
            interfaceC1852320yC3 = null;
        }
        DI diLLLFF = interfaceC1852320yC3.LLLFF();
        if (!(diLLLFF instanceof DI) || diLLLFF == null) {
            return null;
        }
        return (LifecycleOwner) diLLLFF.getInjectionAware().get(LifecycleOwner.class, null);
    }

    @Override // X.InterfaceC1852980yD7
    public final Context LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return ZoomUtils.LJIIIIZZ(context);
    }

    @Override // X.InterfaceC1852980yD7
    public final boolean X(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return PlatformAbility.LIZIZ.getAwemeMain().X(context);
    }

    @Override // X.InterfaceC1852980yD7
    public final String LJIIL(C1852870yCw model) {
        IconInfo iconInfo;
        Intrinsics.checkNotNullParameter(model, "model");
        if (C963210b40.LIZ) {
            Object obj = model.LIZJ;
            if (!(obj instanceof IconInfo) || (iconInfo = (IconInfo) obj) == null) {
                return null;
            }
            return iconInfo.LJJ();
        }
        return FormatExtensionKtKt.toJSONObject(model.LIZJ).optString(MiPushMessage.KEY_TITLE);
    }

    @Override // X.InterfaceC1852980yD7
    public final User LJIJ(C1852870yCw model) {
        Intrinsics.checkNotNullParameter(model, "model");
        Object obj = model.LIZJ;
        if (obj instanceof RecommendFriendsInfo) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo");
            RecommendFriendsInfo recommendFriendsInfo = (RecommendFriendsInfo) obj;
            if (IMFixFetchUserANRSetting.LIZ()) {
                IMUser iMUserLJIIJJI = recommendFriendsInfo.LJIIJJI("SkylightBridgeComponent-getIMUser");
                IMUser.Companion.getClass();
                return IMUser.Companion.LIZLLL(iMUserLJIIJJI);
            }
            IMUser iMUserLJIIJ = recommendFriendsInfo.LJIIJ("SkylightBridgeComponent-getIMUser");
            if (iMUserLJIIJ != null) {
                IMUser.Companion.getClass();
                return IMUser.Companion.LIZLLL(iMUserLJIIJ);
            }
            return null;
        }
        return null;
    }

    @Override // X.InterfaceC1852980yD7
    public final Object LJIJI(C1852870yCw model) {
        RecommendFriendsInfo recommendFriendsInfo;
        Intrinsics.checkNotNullParameter(model, "model");
        boolean z = C963210b40.LIZ;
        if (C963210b40.LIZ) {
            Object obj = model.LIZJ;
            if (!(obj instanceof RecommendFriendsInfo) || (recommendFriendsInfo = (RecommendFriendsInfo) obj) == null) {
                return null;
            }
            return recommendFriendsInfo.LJIILJJIL();
        }
        return FormatExtensionKtKt.toJSONObject(model.LIZJ).optJSONObject("sub_icon");
    }

    @Override // X.InterfaceC1852980yD7
    public final String LJIJJLI(C1852870yCw model) {
        IconInfo iconInfo;
        Map<String, String> mapLJIIJ;
        Intrinsics.checkNotNullParameter(model, "model");
        if (C963210b40.LIZ) {
            Object obj = model.LIZJ;
            if (!(obj instanceof IconInfo) || (iconInfo = (IconInfo) obj) == null || (mapLJIIJ = iconInfo.LJIIJ()) == null) {
                return null;
            }
            return mapLJIIJ.get("post_title");
        }
        JSONObject jSONObjectOptJSONObject = FormatExtensionKtKt.toJSONObject(model.LIZJ).optJSONObject(MiPushMessage.KEY_EXTRA);
        if (jSONObjectOptJSONObject == null) {
            return null;
        }
        return jSONObjectOptJSONObject.optString("post_title");
    }

    @Override // X.InterfaceC1852980yD7
    public final String LJJIIJ(C1852870yCw model) {
        RecommendFriendsInfo recommendFriendsInfo;
        Intrinsics.checkNotNullParameter(model, "model");
        boolean z = C963210b40.LIZ;
        if (C963210b40.LIZ) {
            Object obj = model.LIZJ;
            if (!(obj instanceof RecommendFriendsInfo) || (recommendFriendsInfo = (RecommendFriendsInfo) obj) == null) {
                return null;
            }
            return recommendFriendsInfo.LJIIZILJ();
        }
        return FormatExtensionKtKt.toJSONObject(model.LIZJ).optString("url");
    }

    @Override // X.InterfaceC1852980yD7
    public final Integer LJJIIJZLJL(C1852870yCw model) {
        IconInfo iconInfo;
        Intrinsics.checkNotNullParameter(model, "model");
        boolean z = C963210b40.LIZ;
        if (C963210b40.LIZ) {
            Object obj = model.LIZJ;
            if (!(obj instanceof IconInfo) || (iconInfo = (IconInfo) obj) == null) {
                return null;
            }
            return Integer.valueOf(iconInfo.LJJI());
        }
        return Integer.valueOf(FormatExtensionKtKt.toJSONObject(model.LIZJ).optInt("type"));
    }

    @Override // X.InterfaceC1852980yD7
    public final Integer LJJJJIZL(C1852870yCw model) {
        IconInfo iconInfo;
        Intrinsics.checkNotNullParameter(model, "model");
        boolean z = C963210b40.LIZ;
        if (C963210b40.LIZ) {
            Object obj = model.LIZJ;
            if (!(obj instanceof IconInfo) || (iconInfo = (IconInfo) obj) == null) {
                return null;
            }
            return Integer.valueOf(iconInfo.LJJIFFI());
        }
        return Integer.valueOf(FormatExtensionKtKt.toJSONObject(model.LIZJ).optInt("version"));
    }

    @Override // X.InterfaceC1852980yD7
    public final String LJJJJJ(C1852870yCw model) {
        BaseInfo baseInfo;
        Intrinsics.checkNotNullParameter(model, "model");
        if (C963210b40.LIZ) {
            Object obj = model.LIZJ;
            if (!(obj instanceof IconInfo) || (baseInfo = (BaseInfo) obj) == null) {
                return null;
            }
            return baseInfo.a;
        }
        return FormatExtensionKtKt.toJSONObject(model.LIZJ).optString("from");
    }

    @Override // X.InterfaceC1852980yD7
    public final Boolean LJJJJZ(C1852870yCw model) {
        IconInfo iconInfo;
        Intrinsics.checkNotNullParameter(model, "model");
        boolean z = C963210b40.LIZ;
        if (C963210b40.LIZ) {
            Object obj = model.LIZJ;
            if (!(obj instanceof IconInfo) || (iconInfo = (IconInfo) obj) == null) {
                return null;
            }
            return iconInfo.LJIJJLI();
        }
        return Boolean.valueOf(FormatExtensionKtKt.toJSONObject(model.LIZJ).optBoolean("show_red_dot"));
    }
}
