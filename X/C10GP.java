package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.favorites.folder.FavoritesExternalKt;
import com.ss.android.ugc.aweme.favorites.folder.step.StepChooseVideos2Favorites;
import com.ss.android.ugc.aweme.feed.bl.VideoPreLoadHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FavoritesFolderInfo;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS261S0300000_38;
import kotlin.jvm.internal.ALambdaS563S0200000_38;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10GP, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10GP implements View.OnClickListener {
    public final /* synthetic */ Aweme a;
    public final /* synthetic */ C10GU b;
    public final /* synthetic */ int c;
    public final /* synthetic */ FavoritesFolderInfo d;
    public final /* synthetic */ View e;

    public C10GP(Aweme aweme, C10GU c10gu, int i, FavoritesFolderInfo favoritesFolderInfo, View view) {
        this.a = aweme;
        this.b = c10gu;
        this.c = i;
        this.d = favoritesFolderInfo;
        this.e = view;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C10GP.class.getName());
            LIZ(this, view);
        }
    }

    public static void LIZ(C10GP c10gp, View view) {
        Boolean boolValueOf;
        boolean z;
        long jLongValue;
        Boolean boolValueOf2;
        boolean z2;
        Boolean boolValueOf3;
        FragmentActivity fragmentActivity;
        String aid;
        String simpleName = null;
        boolean z3 = false;
        if (c10gp.a != null) {
            C10GU c10gu = c10gp.b;
            DuxTextView duxTextView = c10gu.e;
            if (duxTextView != null) {
                if (duxTextView.getVisibility() == 0) {
                    z3 = true;
                }
                boolValueOf3 = Boolean.valueOf(z3);
            } else {
                boolValueOf3 = null;
            }
            c10gu.h2(c10gp.c, String.valueOf(c10gp.d.getId()), "cover", C098S.LIZIZ(boolValueOf3));
            C10GU c10gu2 = c10gp.b;
            Aweme aweme = c10gp.a;
            Context context = c10gu2.f;
            if (!(context instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context) == null) {
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                if (currentActivity instanceof FragmentActivity) {
                    fragmentActivity = (FragmentActivity) currentActivity;
                } else {
                    fragmentActivity = null;
                }
            }
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(aid, "folder_fake_item_aid")) {
                C10GE c10ge = C19253310Dw.LIZ;
                C10GE c10geLIZ = C10GF.LIZ();
                c10geLIZ.LJIILIIL = true;
                FavoritesFolderInfo favoritesFolderInfo = c10gu2.g;
                if (favoritesFolderInfo == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("folderInfo");
                    favoritesFolderInfo = null;
                }
                c10geLIZ.LJIIIIZZ = favoritesFolderInfo;
                c10geLIZ.LJIIZILJ.putString("mob_panel_enter_from", "favorite_page");
                c10geLIZ.LJIIZILJ.putString("mob_panel_evoke_by", "add_video1");
                StepChooseVideos2Favorites stepChooseVideos2Favorites = StepChooseVideos2Favorites.LJFF;
                FavoritesExternalKt.LIZ(stepChooseVideos2Favorites, new ALambdaS563S0200000_38(fragmentActivity, c10gu2, 34), null, null, null);
                Intrinsics.checkNotNullParameter(stepChooseVideos2Favorites, "<set-?>");
                c10geLIZ.LIZ = stepChooseVideos2Favorites;
                C19253310Dw.LIZ = c10geLIZ;
                c10geLIZ.LIZ.LJ();
            } else if (aweme != null) {
                if (!NetworkStateManager.getInstance().LIZ()) {
                    DmtToast.makeNeutralToast(c10gu2.f, R.string.network_unavailable).show();
                } else {
                    C562600LvD.LIZ = c10gu2.i;
                    FavoritesExternalKt.LJ(view, fragmentActivity, new ALambdaS261S0300000_38(aweme, c10gu2, fragmentActivity, 12));
                    VideoPreLoadHelper.LIZ(aweme);
                }
            }
        } else {
            if (c10gp.e instanceof SmartImageView) {
                C10GU c10gu3 = c10gp.b;
                DuxTextView duxTextView2 = c10gu3.e;
                if (duxTextView2 != null) {
                    if (duxTextView2.getVisibility() == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolValueOf2 = Boolean.valueOf(z2);
                } else {
                    boolValueOf2 = null;
                }
                c10gu3.h2(c10gp.c, String.valueOf(c10gp.d.getId()), "blank_cover", C098S.LIZIZ(boolValueOf2));
            } else {
                C10GU c10gu4 = c10gp.b;
                DuxTextView duxTextView3 = c10gu4.e;
                if (duxTextView3 != null) {
                    if (duxTextView3.getVisibility() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    boolValueOf = Boolean.valueOf(z);
                } else {
                    boolValueOf = null;
                }
                c10gu4.h2(c10gp.c, String.valueOf(c10gp.d.getId()), "header", C098S.LIZIZ(boolValueOf));
            }
            DuxTextView duxTextView4 = c10gp.b.e;
            if (duxTextView4 != null) {
                duxTextView4.setVisibility(8);
            }
            c10gp.d.setLabelText("");
            C10GU c10gu5 = c10gp.b;
            FavoritesFolderInfo favoritesFolderInfo2 = c10gp.d;
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(c10gu5.f, "//user/my_collection_activity");
            Bundle bundle = new Bundle();
            bundle.putInt("user_favorites_type_key", 0);
            Long id = favoritesFolderInfo2.getId();
            if (id != null) {
                jLongValue = id.longValue();
            } else {
                jLongValue = 0;
            }
            bundle.putLong("folder_id", jLongValue);
            bundle.putLong("state_enter_from", 1L);
            bundle.putString("enter_from", "follow_folder_page");
            bundle.putSerializable("current_selected_folder_info", favoritesFolderInfo2);
            bundle.putBoolean("key_is_from_followed_collect_folder_sub_tab", true);
            smartRouteBuildRoute.withParam(bundle);
            smartRouteBuildRoute.open();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c10gp.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fav1.vie.FavoritesFollowedFolderInfoViewHolder$setClickListener$1", "com_ss_android_ugc_aweme_favorites_viewholder_FavoritesFollowedFolderInfoViewHolder$setClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
