package X;

import Y.ACListenerS37S0200000_24;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.xbridge.XDynamic;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.cmtmanager.CommentManagerActivity;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.model.CommentHintInfo;
import com.ss.android.ugc.aweme.comment.model.CommentSummaryTipsModel;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.ui.CommentViewDelegate;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentColorViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d72, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1041970d72 extends RecyclerView.ViewHolder implements InterfaceC1041650d6W<CommentSummaryTipsModel> {
    public final Fragment a;
    public final ImageView b;
    public final DuxTextView c;
    public final ImageView d;
    public final DuxTextView e;
    public Drawable f;
    public final DuxBadgeView g;
    public CommentSummaryTipsModel h;
    public CommentHintInfo i;
    public VideoCommentPageParam j;
    public final CommentColorMode k;
    public C1043750d9u l;

    /* renamed from: m, reason: collision with root package name */
    public final C1046780dEn f2836m;
    public final C1042710d8E n;

    @Override // X.InterfaceC1041650d6W
    public final void onUnbind() {
        CommentSummaryTipsModel commentSummaryTipsModel = this.h;
        if (commentSummaryTipsModel != null) {
            commentSummaryTipsModel.setShowInList(false);
        }
    }

    @Override // X.InterfaceC1041650d6W
    public final /* bridge */ /* synthetic */ void onBind(CommentSummaryTipsModel commentSummaryTipsModel) {
        h2(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x019e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h2(com.ss.android.ugc.aweme.comment.model.CommentSummaryTipsModel r11) {
        /*
            Method dump skipped, instructions count: 426
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1041970d72.h2(com.ss.android.ugc.aweme.comment.model.CommentSummaryTipsModel):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r7v0, types: [X.0d8E, com.bytedance.ies.xbridge.event.JsEventSubscriber] */
    /* JADX WARN: Type inference failed for: r8v0, types: [X.0dEn, com.bytedance.ies.xbridge.event.JsEventSubscriber] */
    public C1041970d72(ViewGroup viewGroup, final Fragment fragment) throws Throwable {
        C1043750d9u c1043750d9uLIZ;
        CommentColorMode commentColorModeYk1;
        View itemView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d04bb, viewGroup, false);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        super(itemView);
        this.a = fragment;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zi1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zi9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        DuxTextView duxTextView = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.c = duxTextView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zi4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zi5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.d = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zi7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        DuxTextView duxTextView2 = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.e = duxTextView2;
        this.g = (DuxBadgeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zi3);
        CommentColorMode commentColorMode = CommentColorMode.MODE_LIGHT;
        this.k = commentColorMode;
        if (fragment != null) {
            c1043750d9uLIZ = C1037980d0b.LIZ(fragment);
        } else {
            c1043750d9uLIZ = null;
        }
        this.l = c1043750d9uLIZ;
        ?? r8 = new JsEventSubscriber() { // from class: X.0dEn
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                String strAsString;
                String strAsString2;
                String strAsString3;
                String strAsString4;
                String enterFrom;
                String groupId;
                String authorUid;
                XDynamic xDynamic;
                XDynamic xDynamic2;
                XDynamic xDynamic3;
                XDynamic xDynamic4;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                C1041970d72 c1041970d72 = this.a;
                c1041970d72.getClass();
                XReadableMap params = jsEvent.getParams();
                Aweme aweme = null;
                if (params != null && (xDynamic4 = params.get("address")) != null) {
                    strAsString = xDynamic4.asString();
                } else {
                    strAsString = null;
                }
                if (Intrinsics.areEqual(strAsString, String.valueOf(c1041970d72.itemView.getContext().hashCode()))) {
                    Intent intent = new Intent(c1041970d72.itemView.getContext(), (Class<?>) CommentManagerActivity.class);
                    intent.putExtra("comment_manager", "comment_summary");
                    intent.putExtra("评论管理", "评论总结");
                    XReadableMap params2 = jsEvent.getParams();
                    if (params2 != null && (xDynamic3 = params2.get("pointTitle")) != null) {
                        strAsString2 = xDynamic3.asString();
                    } else {
                        strAsString2 = null;
                    }
                    intent.putExtra("list_title", strAsString2);
                    XReadableMap params3 = jsEvent.getParams();
                    if (params3 != null && (xDynamic2 = params3.get("opinionId")) != null) {
                        strAsString3 = xDynamic2.asString();
                    } else {
                        strAsString3 = null;
                    }
                    intent.putExtra("opinion_id", strAsString3);
                    intent.putExtra("comment_mgt_page", "comment_mgt_page_ai");
                    XReadableMap params4 = jsEvent.getParams();
                    if (params4 != null && (xDynamic = params4.get("viewText")) != null) {
                        strAsString4 = xDynamic.asString();
                    } else {
                        strAsString4 = null;
                    }
                    intent.putExtra("opinion_text", strAsString4);
                    VideoCommentPageParam videoCommentPageParam = c1041970d72.j;
                    if (videoCommentPageParam != null) {
                        enterFrom = videoCommentPageParam.getEnterFrom();
                    } else {
                        enterFrom = null;
                    }
                    intent.putExtra("enter_from", enterFrom);
                    VideoCommentPageParam videoCommentPageParam2 = c1041970d72.j;
                    if (videoCommentPageParam2 != null) {
                        groupId = videoCommentPageParam2.getGroupId();
                    } else {
                        groupId = null;
                    }
                    intent.putExtra("group_id", groupId);
                    VideoCommentPageParam videoCommentPageParam3 = c1041970d72.j;
                    if (videoCommentPageParam3 != null) {
                        authorUid = videoCommentPageParam3.getAuthorUid();
                    } else {
                        authorUid = null;
                    }
                    intent.putExtra("author_id", authorUid);
                    SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(c1041970d72.itemView.getContext(), "//comment/manager");
                    smartRouteBuildRoute.withParam(intent);
                    smartRouteBuildRoute.open(100);
                    CommentSummaryTipsModel commentSummaryTipsModel = c1041970d72.h;
                    if (commentSummaryTipsModel != null) {
                        aweme = commentSummaryTipsModel.getAweme();
                    }
                    C1052180dNV.LIZ(c1041970d72.j, aweme, "comment_summary");
                }
            }
        };
        this.f2836m = r8;
        ?? r7 = new JsEventSubscriber() { // from class: X.0d8E
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                String string;
                XReadableMap params;
                String string2;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                C1041970d72 c1041970d72 = this.a;
                c1041970d72.getClass();
                XReadableMap params2 = jsEvent.getParams();
                String string3 = null;
                CommentViewDelegate commentViewDelegate = null;
                if (params2 != null) {
                    string = params2.getString("previousPage");
                } else {
                    string = null;
                }
                if (Intrinsics.areEqual(string, "aiPage") && (params = jsEvent.getParams()) != null && (string2 = params.getString("entranceTitle")) != null && string2.length() != 0) {
                    XReadableMap params3 = jsEvent.getParams();
                    if (params3 != null && params3.getInt("needRemove") == 1) {
                        boolean z = C1044770dBY.LIZ;
                        Fragment fragment2 = c1041970d72.a;
                        C1043750d9u c1043750d9u = c1041970d72.l;
                        if (c1043750d9u != null) {
                            commentViewDelegate = c1043750d9u.F;
                        }
                        C1044770dBY.LJIIJ(fragment2, commentViewDelegate, 507);
                        return;
                    }
                    DuxTextView duxTextView3 = c1041970d72.e;
                    XReadableMap params4 = jsEvent.getParams();
                    if (params4 != null) {
                        string3 = params4.getString("entranceTitle");
                    }
                    duxTextView3.setText(string3);
                }
            }
        };
        this.n = r7;
        if (itemView.getContext() instanceof FragmentActivity) {
            Context context = itemView.getContext();
            CommentColorViewModel commentColorViewModelLIZIZ = C1041280d5v.LIZIZ(context instanceof FragmentActivity ? (FragmentActivity) context : null);
            if (commentColorViewModelLIZIZ != null && (commentColorModeYk1 = commentColorViewModelLIZIZ.Yk1()) != null) {
                commentColorMode = commentColorModeYk1;
            }
            this.k = commentColorMode;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS37S0200000_24(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, 21));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zi2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        C1317904z0 c1317904z0LIZ = C1317804yz.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6);
        Context context2 = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        c1317904z0LIZ.LIZJ.setColor(CommentColorUtil.LIZ(context2, R.color.__res_0x7f06001d, this.k));
        c1317904z0LIZ.LIZIZ(UnitUtils.dp2px(8.0d), UnitUtils.dp2px(8.0d), UnitUtils.dp2px(8.0d), UnitUtils.dp2px(8.0d));
        c1317904z0LIZ.LIZJ();
        EventCenter.registerJsEventSubscriber("openPointCasePage", r8);
        EventCenter.registerJsEventSubscriber("backToCommentPanel", r7);
        if (fragment != null) {
            fragment.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0d74
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    fragment.getLifecycle().removeObserver(this);
                    C1041970d72 c1041970d72 = this;
                    EventCenter.unregisterJsEventSubscriber("openPointCasePage", c1041970d72.f2836m);
                    EventCenter.unregisterJsEventSubscriber("backToCommentPanel", c1041970d72.n);
                }
            });
        }
        duxTextView.setTextSize(1, 14.0f);
        duxTextView2.setTextSize(1, 13.0f);
        Context context3 = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        duxTextView2.setTextColor(CommentColorUtil.LIZ(context3, R.color.TextPrimary, this.k));
    }
}
