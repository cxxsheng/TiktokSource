package X;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.favorites.ui.UserFavoritesNewActivity;
import com.ss.android.ugc.aweme.feed.model.FavoritesFolderInfo;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.snackbar_control.NoticeBiz;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.10IC, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10IC extends C10GH {
    public static final C10IC LJFF = new C10IC();
    public static String LJI = "";
    public static C10GH LJII = new C10GH() { // from class: X.10IB
        @Override // X.C10GH
        public final void LJ() {
            Activity activityLIZ = C10GH.LIZ();
            if (activityLIZ == null) {
                return;
            }
            C10GE c10geLIZ = C19252910Ds.LIZ();
            FavoritesFolderInfo favoritesFolderInfo = c10geLIZ.LJII;
            if (favoritesFolderInfo != null) {
                c10geLIZ.LJIIZILJ.putSerializable("current_selected_folder_info", favoritesFolderInfo);
                c10geLIZ.LJIIZILJ.putString("enter_method", "click_folder_toast");
            } else {
                c10geLIZ.LJIIZILJ.putBoolean("open_all_video_page", true);
                c10geLIZ.LJIIZILJ.putString("enter_method", "click_cancel_toast");
            }
            c10geLIZ.LJIIZILJ.putInt("user_favorites_type_key", 0);
            c10geLIZ.LJIIZILJ.putString("enter_from", c10geLIZ.LIZIZ);
            Bundle bundle = c10geLIZ.LJIIZILJ;
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            Intent intent = new Intent(activityLIZ, (Class<?>) UserFavoritesNewActivity.class);
            if (activityLIZ instanceof Application) {
                intent.addFlags(268435456);
            }
            intent.putExtras(bundle);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activityLIZ, intent);
        }
    };

    @Override // X.C10GH
    public final C10GH LIZIZ() {
        return LJII;
    }

    @Override // X.C10GH
    public final void LJ() {
        Activity activityLIZ = C10GH.LIZ();
        String string = null;
        if (activityLIZ == null) {
            CrashlyticsWrapper.log(6, "FStepAfterAddToF", "create popView failed because the context is null");
        } else {
            C10GE c10geLIZ = C19252910Ds.LIZ();
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = "";
            FavoritesFolderInfo favoritesFolderInfo = c10geLIZ.LJII;
            if (favoritesFolderInfo != null) {
                string = activityLIZ.getString(R.string.__res_0x7f1115c9, favoritesFolderInfo.getName());
            } else {
                String str = C19252910Ds.LIZ().LJJII;
                if (str != null) {
                    if (str.length() == 0) {
                        string = "已添加到收藏";
                    } else {
                        string = str;
                    }
                }
            }
            DuxPopupNotice.Companion companion = DuxPopupNotice.Companion;
            DuxPopupNotice.Builder builder = new DuxPopupNotice.Builder(activityLIZ, new NoticeBiz() { // from class: X.10Jg
            });
            builder.setLeftTitle(string);
            builder.setRightTitle("去看看");
            builder.setLeftIcon(R.drawable.__res_0x7f082b89);
            builder.setCallback(new InterfaceC2285111EPq() { // from class: X.10ID
                @Override // X.InterfaceC2285111EPq
                public final void LIZLLL(DuxPopupNotice obj) {
                    Intrinsics.checkNotNullParameter(obj, "obj");
                }

                @Override // X.InterfaceC2285111EPq
                public final void LIZ(DuxPopupNotice obj) {
                    Intrinsics.checkNotNullParameter(obj, "obj");
                }

                @Override // X.InterfaceC2285111EPq
                public final void LIZIZ(DuxPopupNotice obj) {
                    Intrinsics.checkNotNullParameter(obj, "obj");
                }

                @Override // X.InterfaceC2285111EPq
                public final void LIZJ(DuxPopupNotice obj) {
                    Intrinsics.checkNotNullParameter(obj, "obj");
                    C10IC.LJFF.LIZLLL.LJ();
                }
            });
            builder.setRightIconAttrs(AFLambdaS353S0000000_1.get$arr$(158));
            builder.setPopViewClickAction(new ALambdaS922S0100000_38(objectRef, (Ref.ObjectRef<String>) 302));
            builder.setOutsideTouchable(true);
            DuxPopupNotice duxPopupNoticeBuild = builder.build();
            if (duxPopupNoticeBuild != null) {
                duxPopupNoticeBuild.show();
            }
        }
        String str2 = LJI;
        if (str2.length() == 0) {
            LJFF.getClass();
            if (C19252910Ds.LIZ().LJII != null) {
                str2 = "folder_toast";
            } else {
                str2 = "cancel_toast";
            }
        }
        C10H8.LJIIJ(str2, C19252910Ds.LIZ().LJIJJ);
        LJI = "";
    }

    @Override // X.C10GH
    public final void LJFF(C10GH c10gh) {
        Intrinsics.checkNotNullParameter(c10gh, "<set-?>");
        LJII = c10gh;
    }
}
