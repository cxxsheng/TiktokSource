package X;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.sharer.model.VisualMode;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HEP, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HEP {
    public final C0CZB LIZ;
    public RemoteImageView LIZIZ;

    public C1HEP(C0CZB channelDesc) {
        Intrinsics.checkNotNullParameter(channelDesc, "channelDesc");
        this.LIZ = channelDesc;
    }

    public final void LIZ(C1HEQ iconModel, VisualMode mode) {
        C1HEN c1hen;
        String str;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(iconModel, "iconModel");
        Intrinsics.checkNotNullParameter(mode, "mode");
        iconModel.LJII = mode;
        C0CZB channelDesc = this.LIZ;
        Intrinsics.checkNotNullParameter(channelDesc, "channelDesc");
        iconModel.LJIIIIZZ = channelDesc;
        if (C1122910fDa.LJFF.LJ()) {
            if (!TextUtils.isEmpty(iconModel.LJIIIIZZ.LIZ().get(iconModel.LIZ() + iconModel.LJII.getSuffix()))) {
                str = iconModel.LJIIIIZZ.LIZ().get(iconModel.LIZ() + iconModel.LJII.getSuffix());
            } else {
                str = iconModel.LJIIIIZZ.LIZ().get(iconModel.LIZ());
            }
            if (!TextUtils.isEmpty(str)) {
                try {
                    Object objFromJson = new Gson().fromJson(str, UrlModel.class);
                    Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                    iconModel.LIZ = (UrlModel) objFromJson;
                    iconModel.LJFF = 3;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha13.ui.sha184", "chmod", "java/lang/Exception", ProfileManager.VERSION);
                    CrashlyticsWrapper.log(4, "iconModel", "urlModel parse exception");
                }
            } else {
                Map<String, String> mapLIZ = iconModel.LJIIIIZZ.LIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(iconModel.LIZIZ());
                sb.append(iconModel.LJII.getSuffix());
                if (!TextUtils.isEmpty(mapLIZ.get(StringBuilderCache.release(sb)))) {
                    Map<String, String> mapLIZ2 = iconModel.LJIIIIZZ.LIZ();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(iconModel.LIZIZ());
                    sb2.append(iconModel.LJII.getSuffix());
                    str2 = mapLIZ2.get(StringBuilderCache.release(sb2));
                } else {
                    str2 = iconModel.LJIIIIZZ.LIZ().get(iconModel.LIZIZ());
                }
                if (!TextUtils.isEmpty(str2)) {
                    Uri uri = Uri.parse(str2);
                    Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                    iconModel.LIZIZ = uri;
                    iconModel.LJFF = 2;
                } else {
                    Map<String, String> mapLIZ3 = iconModel.LJIIIIZZ.LIZ();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(iconModel.LJI);
                    sb3.append(iconModel.LJII.getSuffix());
                    if (!TextUtils.isEmpty(mapLIZ3.get(StringBuilderCache.release(sb3)))) {
                        Map<String, String> mapLIZ4 = iconModel.LJIIIIZZ.LIZ();
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(iconModel.LJI);
                        sb4.append(iconModel.LJII.getSuffix());
                        str3 = mapLIZ4.get(StringBuilderCache.release(sb4));
                    } else {
                        str3 = iconModel.LJIIIIZZ.LIZ().get(iconModel.LJI);
                    }
                    if (!TextUtils.isEmpty(str3)) {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append(str3);
                        sb5.append(".png");
                        iconModel.LIZJ = StringBuilderCache.release(sb5);
                        iconModel.LJFF = 1;
                    }
                }
            }
        }
        RemoteImageView remoteImageView = this.LIZIZ;
        if (remoteImageView == null) {
            return;
        }
        int i = iconModel.LJFF;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                c1hen = new C1HEN();
                            } else {
                                c1hen = new C1HEN() { // from class: X.1HER
                                    @Override // X.C1HEN
                                    public final void LIZ(C1HEQ iconModel2, RemoteImageView iconView) {
                                        int i2;
                                        Intrinsics.checkNotNullParameter(iconModel2, "iconModel");
                                        Intrinsics.checkNotNullParameter(iconView, "iconView");
                                        if (iconModel2.getIconId() == 0) {
                                            return;
                                        }
                                        StringBuilder sb6 = StringBuilderCache.get();
                                        sb6.append("bind icon and view tint color res ");
                                        sb6.append(iconModel2.LJIIIZ);
                                        CrashlyticsWrapper.log("DuxTintIconShareStrategy", StringBuilderCache.release(sb6));
                                        Drawable drawable = ContextCompat.getDrawable(iconView.getContext(), iconModel2.getIconId());
                                        if (drawable != null) {
                                            DrawableCompat.wrap(drawable);
                                            drawable.mutate();
                                            if (C1087830eJ0.LIZ[iconModel2.LJII.ordinal()] == 1) {
                                                i2 = iconModel2.LJIIJJI;
                                            } else {
                                                i2 = iconModel2.LJIIL;
                                            }
                                            DrawableCompat.setTint(drawable, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(iconView.getContext(), i2));
                                            iconView.setImageDrawable(drawable);
                                        }
                                    }
                                };
                            }
                        } else {
                            c1hen = new C1HEN() { // from class: X.1HES
                                @Override // X.C1HEN
                                public final void LIZ(C1HEQ iconModel2, RemoteImageView iconView) {
                                    Intrinsics.checkNotNullParameter(iconModel2, "iconModel");
                                    Intrinsics.checkNotNullParameter(iconView, "iconView");
                                    if (iconModel2.getIconId() == 0) {
                                        return;
                                    }
                                    StringBuilder sb6 = StringBuilderCache.get();
                                    sb6.append("bind icon and view tint color res ");
                                    sb6.append(iconModel2.LJIIIZ);
                                    CrashlyticsWrapper.log("DuxTintIconShareStrategy", StringBuilderCache.release(sb6));
                                    if (iconModel2.LJIIIZ == null && iconModel2.LJIIJ == null) {
                                        super.LIZ(iconModel2, iconView);
                                        return;
                                    }
                                    Drawable drawable = ContextCompat.getDrawable(iconView.getContext(), iconModel2.getIconId());
                                    if (drawable == null) {
                                        return;
                                    }
                                    DrawableCompat.wrap(drawable);
                                    drawable.mutate();
                                    Integer num = iconModel2.LJIIJ;
                                    if (num != null) {
                                        DrawableCompat.setTint(drawable, num.intValue());
                                        return;
                                    }
                                    Integer num2 = iconModel2.LJIIIZ;
                                    if (num2 != null) {
                                        DrawableCompat.setTint(drawable, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(iconView.getContext(), num2.intValue()));
                                    }
                                    iconView.setImageDrawable(drawable);
                                }
                            };
                        }
                    } else {
                        c1hen = new C1HEN() { // from class: X.1HEO
                            @Override // X.C1HEN
                            public final void LIZ(C1HEQ iconModel2, RemoteImageView iconView) {
                                Intrinsics.checkNotNullParameter(iconModel2, "iconModel");
                                Intrinsics.checkNotNullParameter(iconView, "iconView");
                                super.LIZ(iconModel2, iconView);
                                FrescoHelper.LJIIJJI(iconModel2.LIZ, iconView);
                            }
                        };
                    }
                } else {
                    c1hen = new C1HEN() { // from class: X.1HEM
                        @Override // X.C1HEN
                        public final void LIZ(C1HEQ iconModel2, RemoteImageView iconView) {
                            Intrinsics.checkNotNullParameter(iconModel2, "iconModel");
                            Intrinsics.checkNotNullParameter(iconView, "iconView");
                            int iconId = iconModel2.getIconId();
                            GenericDraweeHierarchy hierarchy = iconView.getHierarchy();
                            if (hierarchy != null) {
                                hierarchy.setPlaceholderImage(iconId);
                                hierarchy.setFailureImage(iconId);
                            } else {
                                GenericDraweeHierarchyBuilder genericDraweeHierarchyBuilderNewInstance = GenericDraweeHierarchyBuilder.newInstance(iconView.getResources());
                                genericDraweeHierarchyBuilderNewInstance.setFailureImage(iconId);
                                genericDraweeHierarchyBuilderNewInstance.setPlaceholderImage(iconId);
                                iconView.setHierarchy(genericDraweeHierarchyBuilderNewInstance.build());
                            }
                            FrescoHelper.bindImage(iconView, iconModel2.LIZIZ.toString());
                        }
                    };
                }
            } else {
                c1hen = new C1HEN() { // from class: X.1HET
                    @Override // X.C1HEN
                    public final void LIZ(C1HEQ iconModel2, RemoteImageView iconView) {
                        Intrinsics.checkNotNullParameter(iconModel2, "iconModel");
                        Intrinsics.checkNotNullParameter(iconView, "iconView");
                        String str4 = iconModel2.LIZJ;
                        C1122910fDa c1122910fDa = C1122910fDa.LJFF;
                        if (!c1122910fDa.LIZ(str4)) {
                            super.LIZ(iconModel2, iconView);
                        } else if (c1122910fDa.LIZJ(str4) == null) {
                            super.LIZ(iconModel2, iconView);
                        } else {
                            iconView.setImageDrawable(c1122910fDa.LIZJ(str4));
                        }
                    }
                };
            }
        } else {
            c1hen = new C1HEN();
        }
        c1hen.LIZ(iconModel, remoteImageView);
    }
}
