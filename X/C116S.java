package X;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.ui.common.BulletCardView;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.LynxView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.hotsoon.flame.api.IFlameService;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.116S, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C116S extends AbstractC1060640db9 {
    public BulletCardView h;
    public String j;
    public boolean k;

    /* renamed from: m, reason: collision with root package name */
    public boolean f3974m;
    public boolean n;
    public boolean l = true;
    public boolean o = true;

    @Override // X.AbstractC1060640db9, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/comment/flamelist/FlameListFragment";
    }

    @Override // X.AbstractC1060640db9, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "FlameListFragment";
    }

    @Override // X.InterfaceC1057810dWa
    public final String getTabDisplayTitle() {
        return "送火苗";
    }

    @Override // X.InterfaceC1057810dWa
    public final RecyclerView provideScrollView() {
        return null;
    }

    @Override // X.AbstractC1060640db9
    public final int uV() {
        return 10;
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        BulletCardView bulletCardView = this.h;
        if (bulletCardView != null) {
            bulletCardView.release();
        }
    }

    @Override // X.AbstractC1060640db9
    public final void onTabUnSelected() {
        this.f3974m = false;
        BulletCardView bulletCardView = this.h;
        if (bulletCardView != null) {
            bulletCardView.onEnterBackground();
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        BulletCardView bulletCardView;
        super.onPause();
        if (this.f3974m && this.n && (bulletCardView = this.h) != null) {
            bulletCardView.onEnterBackground();
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        BulletCardView bulletCardView;
        super.onResume();
        if (this.f3974m && this.n && (bulletCardView = this.h) != null) {
            bulletCardView.onEnterForeground();
        }
    }

    @Override // X.AbstractC1060640db9
    public final View wV() {
        View viewRealView;
        String string;
        LynxView lynxView;
        IKitViewService kitView;
        BulletCardView bulletCardView = this.h;
        View viewFindViewByIdSelector = null;
        if (bulletCardView != null && (kitView = bulletCardView.getKitView()) != null) {
            viewRealView = kitView.realView();
        } else {
            viewRealView = null;
        }
        if ((viewRealView instanceof LynxView) && (lynxView = (LynxView) viewRealView) != null) {
            viewFindViewByIdSelector = lynxView.findViewByIdSelector("comment_flame_list_scroll_view");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("provideScrollViewExt = ");
        if (viewFindViewByIdSelector == null || (string = viewFindViewByIdSelector.toString()) == null) {
            string = "null";
        }
        sb.append(string);
        StringBuilderCache.release(sb);
        return viewFindViewByIdSelector;
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x0149  */
    @Override // X.AbstractC1060640db9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void refresh() {
        /*
            Method dump skipped, instructions count: 374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C116S.refresh():void");
    }

    @Override // X.AbstractC1060640db9, X.InterfaceC1057810dWa
    public final void onTabSelected(String str) {
        String curUserId;
        String aid;
        String authorUid;
        String string;
        Map<String, Object> extra;
        Object obj;
        this.f3974m = true;
        if (!this.l) {
            BulletCardView bulletCardView = this.h;
            if (bulletCardView != null) {
                bulletCardView.onEnterForeground();
            }
            IFlameService iFlameService = (IFlameService) ServiceManager.get().getService(IFlameService.class);
            IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
            String eventType = null;
            if (iAccountUserServiceUserService != null) {
                curUserId = iAccountUserServiceUserService.getCurUserId();
            } else {
                curUserId = null;
            }
            Aweme aweme = this.c;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            Aweme aweme2 = this.c;
            if (aweme2 != null) {
                authorUid = aweme2.getAuthorUid();
            } else {
                authorUid = null;
            }
            VideoCommentPageParam videoCommentPageParam = this.d;
            if (videoCommentPageParam != null) {
                eventType = videoCommentPageParam.getEventType();
            }
            VideoCommentPageParam videoCommentPageParam2 = this.d;
            if (videoCommentPageParam2 == null || (extra = videoCommentPageParam2.getExtra()) == null || (obj = extra.get("flame_list_entrance")) == null || (string = obj.toString()) == null) {
                string = "flame_board_from_comment";
            }
            iFlameService.sendClickFlameBoardEntranceEvent(curUserId, aid, authorUid, eventType, string);
        }
    }

    @Override // X.AbstractC1060640db9, X.InterfaceC1057810dWa
    public final void onPageParamChange(VideoCommentPageParam videoCommentPageParam, boolean z) {
        BulletCardView bulletCardView;
        super.onPageParamChange(videoCommentPageParam, z);
        this.k = z;
        if (z && (bulletCardView = this.h) != null) {
            bulletCardView.removeKitView();
        }
    }

    @Override // X.AbstractC1060640db9, X.InterfaceC1057810dWa
    public final void onCommentPageDismiss(Activity activity, String clickType) {
        BulletCardView bulletCardView;
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        if (this.f3974m && (bulletCardView = this.h) != null) {
            bulletCardView.onEnterBackground();
        }
        this.n = false;
    }

    @Override // X.AbstractC1060640db9, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.h = (BulletCardView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d_h_res_0x7f0a202b);
    }

    @Override // X.AbstractC1060640db9, X.InterfaceC1057810dWa
    public final void onCommentPageShow(Activity activity, Integer num) {
        String curUserId;
        String aid;
        String authorUid;
        Map<String, Object> extra;
        Object obj;
        String string;
        String string2;
        Map<String, Object> extra2;
        Object obj2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCommentPageShow :pageToShow =  ");
        sb.append(num);
        StringBuilderCache.release(sb);
        if (num != null && num.intValue() == 10) {
            this.n = true;
            vV("");
        }
        String str = "flame_board_from_comment";
        if (this.f && !this.k) {
            String str2 = this.j;
            VideoCommentPageParam videoCommentPageParam = this.d;
            if (videoCommentPageParam == null || (extra2 = videoCommentPageParam.getExtra()) == null || (obj2 = extra2.get("flame_list_entrance")) == null || (string2 = obj2.toString()) == null) {
                string2 = "flame_board_from_comment";
            }
            if (!TextUtils.equals(str2, string2)) {
                refresh();
            }
        }
        if (this.f && num != null && 10 == num.intValue()) {
            BulletCardView bulletCardView = this.h;
            if (bulletCardView != null) {
                bulletCardView.onEnterForeground();
            }
            IFlameService iFlameService = (IFlameService) ServiceManager.get().getService(IFlameService.class);
            IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
            String eventType = null;
            if (iAccountUserServiceUserService != null) {
                curUserId = iAccountUserServiceUserService.getCurUserId();
            } else {
                curUserId = null;
            }
            Aweme aweme = this.c;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            Aweme aweme2 = this.c;
            if (aweme2 != null) {
                authorUid = aweme2.getAuthorUid();
            } else {
                authorUid = null;
            }
            VideoCommentPageParam videoCommentPageParam2 = this.d;
            if (videoCommentPageParam2 != null) {
                eventType = videoCommentPageParam2.getEventType();
            }
            VideoCommentPageParam videoCommentPageParam3 = this.d;
            if (videoCommentPageParam3 != null && (extra = videoCommentPageParam3.getExtra()) != null && (obj = extra.get("flame_list_entrance")) != null && (string = obj.toString()) != null) {
                str = string;
            }
            iFlameService.sendClickFlameBoardEntranceEvent(curUserId, aid, authorUid, eventType, str);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.l = false;
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0440, viewGroup, false);
    }
}
