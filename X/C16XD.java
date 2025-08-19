package X;

import Y.AObjectS179S0100000_42;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import androidx.core.app.ComponentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.bullet.service.base.api.IBulletUIComponent;
import com.bytedance.ies.bullet.service.base.router.config.RouterOpenConfig;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.poi.anchor.AnchorPublishScene;
import com.ss.android.ugc.aweme.poi.anchor.common.PublishNoticeViewModel$fetchUserPoiTaskStatus$1;
import com.ss.android.ugc.aweme.poi.anchor.common.model.EntranceNoticeInfo;
import com.ss.android.ugc.aweme.services.publish.AVPublishExtensionComponent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* renamed from: X.16XD, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16XD implements InterfaceC20837316Zc {
    public final C16XJ LIZ;
    public final List<String> LIZIZ;
    public final List<EntranceNoticeInfo.Type> LIZJ;
    public Activity LIZLLL;

    public C16XD(C16XJ viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.LIZ = viewModel;
        this.LIZIZ = new ArrayList();
        this.LIZJ = new ArrayList();
    }

    @Override // X.InterfaceC20837316Zc
    public final boolean LIZJ(AnchorPublishScene scene) {
        C16XI c16xi;
        Intrinsics.checkNotNullParameter(scene, "scene");
        C16XC c16xc = this.LIZ.LIZIZ;
        if (c16xc != null) {
            c16xi = c16xc.LJI;
        } else {
            c16xi = null;
        }
        boolean z = false;
        if (c16xi == null) {
            return false;
        }
        if (C16XF.LIZ[c16xi.LIZ.ordinal()] != 1 || scene == AnchorPublishScene.Poi || scene == AnchorPublishScene.GeneralAnchor) {
            z = true;
        }
        boolean zContains = ((ArrayList) this.LIZJ).contains(c16xi.LIZ);
        Activity activity = this.LIZLLL;
        if (z && activity != null && !zContains) {
            DmtToast.makeNeutralToast(activity, c16xi.LIZIZ).show();
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC20837316Zc
    public final boolean LIZIZ(final AnchorPublishScene scene) {
        List<EntranceNoticeInfo> list;
        Object next;
        String str;
        Activity activity;
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (NetworkUtils.isNetworkAvailable(this.LIZLLL) && this.LIZLLL != null) {
            C16XC c16xc = this.LIZ.LIZIZ;
            String str2 = null;
            if (c16xc == null || (list = c16xc.LJFF) == null) {
                return false;
            }
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    EntranceNoticeInfo entranceNoticeInfo = (EntranceNoticeInfo) next;
                    if (C16XF.LIZ[entranceNoticeInfo.LIZ.ordinal()] == 1 && scene != AnchorPublishScene.Poi && scene != AnchorPublishScene.GeneralAnchor) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    boolean zContains = ((ArrayList) this.LIZIZ).contains(entranceNoticeInfo.LJ);
                    C16XJ c16xj = this.LIZ;
                    c16xj.getClass();
                    boolean z3 = !c16xj.LIZ.LIZIZ(entranceNoticeInfo.LJIIJ, entranceNoticeInfo.LJ);
                    if (z2 && !zContains && z3) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            final EntranceNoticeInfo entranceNoticeInfo2 = (EntranceNoticeInfo) next;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("scene:");
            sb.append(scene);
            sb.append(", size:");
            sb.append(list.size());
            sb.append(", notice ");
            if (entranceNoticeInfo2 != null) {
                str = entranceNoticeInfo2.LIZLLL;
            } else {
                str = null;
            }
            sb.append(str);
            sb.append(", id:");
            if (entranceNoticeInfo2 != null) {
                str2 = entranceNoticeInfo2.LJ;
            }
            sb.append(str2);
            ALog.d("NoticeManager", StringBuilderCache.release(sb));
            if (entranceNoticeInfo2 != null && (activity = this.LIZLLL) != 0 && entranceNoticeInfo2.LJI.length() != 0) {
                try {
                    Uri.Builder builderBuildUpon = Uri.parse(entranceNoticeInfo2.LJI).buildUpon();
                    builderBuildUpon.appendQueryParameter("violation_time_date_utc", entranceNoticeInfo2.LIZIZ);
                    builderBuildUpon.appendQueryParameter("violation_reason", entranceNoticeInfo2.LIZJ);
                    builderBuildUpon.appendQueryParameter("punishment", entranceNoticeInfo2.LIZLLL);
                    builderBuildUpon.appendQueryParameter("punishment_id", entranceNoticeInfo2.LJ);
                    builderBuildUpon.appendQueryParameter("punish_start_time_utc", entranceNoticeInfo2.LJIIIIZZ);
                    builderBuildUpon.appendQueryParameter("punish_end_time_utc", entranceNoticeInfo2.LJIIIZ);
                    builderBuildUpon.appendQueryParameter("appeal_deadline_date_utc", entranceNoticeInfo2.LJFF);
                    builderBuildUpon.appendQueryParameter("source", String.valueOf(entranceNoticeInfo2.LJIIJ));
                    builderBuildUpon.appendQueryParameter("violation_detail_schema", entranceNoticeInfo2.LJII);
                    if (activity instanceof LifecycleOwner) {
                        if (((LifecycleOwner) activity).getLifecycle().getCurrentState() != Lifecycle.State.RESUMED) {
                            z = true;
                        } else {
                            z = false;
                        }
                        builderBuildUpon.appendQueryParameter("delay_open", String.valueOf(z));
                    }
                    Uri uriBuild = builderBuildUpon.build();
                    if (uriBuild != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("show scene:");
                        sb2.append(scene);
                        sb2.append(", url:");
                        sb2.append(uriBuild);
                        ALog.d("NoticeManager", StringBuilderCache.release(sb2));
                        BulletSdk bulletSdk = BulletSdk.INSTANCE;
                        RouterOpenConfig routerOpenConfig = new RouterOpenConfig();
                        routerOpenConfig.setUiLifecycleListener(new C543870LEo() { // from class: X.16XE
                            @Override // X.C543870LEo, com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                            public final void onClose(IBulletUIComponent component) {
                                Intrinsics.checkNotNullParameter(component, "component");
                                this.a.LIZIZ(scene);
                            }

                            @Override // X.C543870LEo, com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                            public final void onLoadSuccess(IBulletUIComponent component) {
                                Intrinsics.checkNotNullParameter(component, "component");
                                C16XJ c16xj2 = this.a.LIZ;
                                EntranceNoticeInfo notice = entranceNoticeInfo2;
                                c16xj2.getClass();
                                Intrinsics.checkNotNullParameter(notice, "notice");
                                c16xj2.LIZ.LIZLLL(notice.LJ, notice.LJIIJ, notice.LIZ);
                            }

                            @Override // X.C543870LEo, com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                            public final void onLoadFailed(IBulletUIComponent iBulletUIComponent, Throwable throwable) {
                                Intrinsics.checkNotNullParameter(throwable, "throwable");
                                ((ArrayList) this.a.LIZIZ).add(entranceNoticeInfo2.LJ);
                            }
                        });
                        bulletSdk.open(activity, uriBuild, routerOpenConfig, "default_bid");
                        return true;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.com.NoticeManager", "prepareData", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e, "Poi-Publish-Monitor parse notice alert url failed");
                }
            }
            return false;
        }
        ALog.e("PoiNoticeManager", "context must be activity");
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r9v3, types: [androidx.lifecycle.LifecycleOwner] */
    @Override // X.InterfaceC20837316Zc
    public final void LIZ(Context context, AVPublishExtensionComponent aVPublishExtensionComponent, C16XM c16xm, String str) {
        if (context instanceof ComponentActivity) {
            this.LIZLLL = (Activity) context;
            C16XK c16xk = this.LIZ.LIZJ;
            AVPublishExtensionComponent aVPublishExtensionComponent2 = aVPublishExtensionComponent;
            if (aVPublishExtensionComponent == null) {
                aVPublishExtensionComponent2 = (LifecycleOwner) context;
            }
            c16xk.observe(aVPublishExtensionComponent2, new AObjectS179S0100000_42(c16xm, 107));
            C16XJ c16xj = this.LIZ;
            c16xj.getClass();
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new PublishNoticeViewModel$fetchUserPoiTaskStatus$1(c16xj, str, null), 3, null);
            return;
        }
        "attach context must be an activity".toString();
        throw new IllegalStateException("attach context must be an activity");
    }
}
