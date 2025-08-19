package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.model.AppImageUri;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.search.history.ui.AbsHistoryViewHolder;
import com.ss.android.ugc.aweme.im.search.ui.ImSearchHistoryViewModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yJy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1857230yJy extends AbsHistoryViewHolder {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1857230yJy(View itemView, C1857220yJx adapter) {
        super(itemView, adapter);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
    }

    public final void m2(final AbstractC1861480yQp abstractC1861480yQp, final boolean z) {
        final InterfaceC1857730yKm interfaceC1857730yKmLJIIJ = abstractC1861480yQp.LJIIJ();
        AppImageUri avatar = interfaceC1857730yKmLJIIJ.getAvatar();
        if (avatar == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("uri=null, sessionId=");
            sb.append(interfaceC1857730yKmLJIIJ.getId());
            sb.append(", name=");
            sb.append(interfaceC1857730yKmLJIIJ.getTitle());
            IMLog.LIZJ(StringBuilderCache.release(sb));
            hide();
            return;
        }
        show();
        ImFrescoHelper.LJJIIZ(j2(), avatar, "NoticeHistoryViewHolder");
        h2(false);
        String title = interfaceC1857730yKmLJIIJ.getTitle();
        String str = "";
        if (title == null) {
            title = "";
        }
        i2(title);
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new View.OnClickListener() { // from class: X.0L1U
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, C0L1U.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(C0L1U c0l1u, View view) {
                String simpleName;
                c0l1u.getClass();
                if (!C1373505Ja.LIZIZ(view, 1200)) {
                    Intrinsics.checkNotNull(view);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("clicked session. sessionId=");
                    sb2.append(interfaceC1857730yKmLJIIJ.getId());
                    sb2.append(", name=");
                    sb2.append(interfaceC1857730yKmLJIIJ.getTitle());
                    IMLog.i(StringBuilderCache.release(sb2));
                    this.k2();
                    if (!z) {
                        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                        if (!platformAbility.getAwemeNotice().LJIIIIZZ(abstractC1861480yQp)) {
                            IMLog.i("adding notice session to conv list");
                            platformAbility.getAwemeNotice().LJJIZ(abstractC1861480yQp);
                        }
                    }
                    Function5<View, View, Integer, Integer, Map<String, String>, Unit> function5LIZ = interfaceC1857730yKmLJIIJ.LIZ();
                    if (function5LIZ != null) {
                        View itemView2 = this.itemView;
                        Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                        function5LIZ.invoke(itemView2, this.j2(), Integer.valueOf(this.getAdapterPosition()), 1, MapsKt__MapsKt.emptyMap());
                    }
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(System.currentTimeMillis());
                        sb3.append(",2,");
                        sb3.append(c0l1u.toString());
                        sb3.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb3.append(simpleName);
                        sb3.append(',');
                        sb3.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb3.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sea.hi.ui.NoticeHistoryViewHolder$bindInteract$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_search_history_ui_NoticeHistoryViewHolder$bindInteract$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        ImSearchHistoryViewModel imSearchHistoryViewModel = this.a.a;
        String id = interfaceC1857730yKmLJIIJ.getId();
        if (id != null) {
            str = id;
        }
        imSearchHistoryViewModel.al1(str, avatar, interfaceC1857730yKmLJIIJ.getTitle());
    }

    public final void o2(final AbstractC1859050yMu abstractC1859050yMu, final boolean z) {
        AppImageUri appImageUriLIZJ = abstractC1859050yMu.LIZJ();
        if (appImageUriLIZJ == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("uri=null, sessionId=");
            sb.append(abstractC1859050yMu.LJIIZILJ());
            sb.append(", name=");
            sb.append(abstractC1859050yMu.LJIIIZ());
            IMLog.LIZJ(StringBuilderCache.release(sb));
            hide();
            return;
        }
        show();
        ImFrescoHelper.LJJIIZ(j2(), appImageUriLIZJ, "NoticeHistoryViewHolder");
        h2(false);
        String strLJIIIZ = abstractC1859050yMu.LJIIIZ();
        Intrinsics.checkNotNullExpressionValue(strLJIIIZ, "getName(...)");
        i2(strLJIIIZ);
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new View.OnClickListener() { // from class: X.0L1T
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, C0L1T.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(C0L1T c0l1t, View view) {
                String simpleName;
                c0l1t.getClass();
                if (!C1373505Ja.LIZIZ(view, 1200)) {
                    Intrinsics.checkNotNull(view);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("clicked session. sessionId=");
                    sb2.append(abstractC1859050yMu.LJIIZILJ());
                    sb2.append(", name=");
                    sb2.append(abstractC1859050yMu.LJIIIZ());
                    IMLog.i(StringBuilderCache.release(sb2));
                    this.k2();
                    if (!z) {
                        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                        if (!platformAbility.getAwemeNotice().LJ(abstractC1859050yMu)) {
                            IMLog.i("adding notice session to conv list");
                            platformAbility.getAwemeNotice().LJIJJLI(abstractC1859050yMu);
                        }
                    }
                    C0K8O c0k8o = abstractC1859050yMu.p;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("action=");
                    sb3.append(c0k8o);
                    IMLog.i(StringBuilderCache.release(sb3));
                    if (c0k8o != null) {
                        c0k8o.LIZ(view.getContext(), abstractC1859050yMu, 1, this.getAdapterPosition(), null);
                    }
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append(System.currentTimeMillis());
                        sb4.append(",2,");
                        sb4.append(c0l1t.toString());
                        sb4.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb4.append(simpleName);
                        sb4.append(',');
                        sb4.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb4.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sea.hi.ui.NoticeHistoryViewHolder$bindSession$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_search_history_ui_NoticeHistoryViewHolder$bindSession$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        ImSearchHistoryViewModel imSearchHistoryViewModel = this.a.a;
        String strLJIIZILJ = abstractC1859050yMu.LJIIZILJ();
        Intrinsics.checkNotNullExpressionValue(strLJIIZILJ, "getSessionID(...)");
        imSearchHistoryViewModel.al1(strLJIIZILJ, appImageUriLIZJ, abstractC1859050yMu.LJIIIZ());
    }
}
