package X;

import O.O;
import Y.ACallableS429S0100000_42;
import Y.ACallableS433S0100000_47;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.livewallpaper.AmeLiveWallpaper;
import com.ss.android.ugc.aweme.livewallpaper.model.LiveWallPaperBean;
import com.ss.android.ugc.aweme.video.FileHelper;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* renamed from: X.1BrH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2222081BrH {
    public static final C2222081BrH LJFF = new C2222081BrH();
    public final List<LiveWallPaperBean> LIZ;
    public final Gson LIZIZ = new Gson();
    public final InterfaceC2222111BrK LIZJ;
    public final LiveWallPaperBean LIZLLL;
    public final Map<String, InterfaceC2214721BfP> LJ;

    public final void LIZIZ() {
        InterfaceC2222111BrK interfaceC2222111BrK;
        Iterator<LiveWallPaperBean> it = this.LIZ.iterator();
        boolean z = false;
        while (it.hasNext()) {
            LiveWallPaperBean next = it.next();
            if (!next.isValid()) {
                Task.callInBackground(new ACallableS433S0100000_47(next, 11));
                it.remove();
                z = true;
            }
        }
        if (z && (interfaceC2222111BrK = this.LIZJ) != null) {
            interfaceC2222111BrK.LJ(GsonProtectorUtils.toJson(this.LIZIZ, this.LIZ));
        }
    }

    public final List<LiveWallPaperBean> LIZJ() {
        String strLJFF;
        List list;
        if (!CollectionUtils.isEmpty(this.LIZ)) {
            LIZIZ();
            return this.LIZ;
        }
        InterfaceC2222111BrK interfaceC2222111BrK = this.LIZJ;
        if (interfaceC2222111BrK != null) {
            strLJFF = interfaceC2222111BrK.LJFF();
        } else {
            strLJFF = "";
        }
        if (TextUtils.isEmpty(strLJFF)) {
            return new LinkedList();
        }
        try {
            list = (List) this.LIZIZ.fromJson(strLJFF, new TypeToken<List<LiveWallPaperBean>>() { // from class: X.0BRQ
            }.getType());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.liv14.uti.liv129", "glivwal2pap", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            list = null;
        }
        if (CollectionUtils.isEmpty(list)) {
            return new LinkedList();
        }
        this.LIZ.addAll(list);
        LIZIZ();
        return this.LIZ;
    }

    public C2222081BrH() {
        this.LIZ = new LinkedList();
        try {
            this.LIZJ = (InterfaceC2222111BrK) C20801216Lf.LIZ(ApplicationHolder.getApplication(), InterfaceC2222111BrK.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.liv14.uti.liv129", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            CrashlyticsWrapper.log(O.C("LiveWallPaperManager getSP failed ", th.getMessage()));
        }
        if (this.LIZJ != null) {
            C2222131BrM c2222131BrMNewBuilder = LiveWallPaperBean.newBuilder();
            c2222131BrMNewBuilder.LIZJ = this.LIZJ.LJI();
            c2222131BrMNewBuilder.LIZLLL = this.LIZJ.Z0();
            c2222131BrMNewBuilder.LJ = this.LIZJ.LIZ();
            c2222131BrMNewBuilder.LJFF = this.LIZJ.getSource();
            this.LIZLLL = new LiveWallPaperBean(c2222131BrMNewBuilder);
        } else {
            this.LIZLLL = new LiveWallPaperBean(LiveWallPaperBean.newBuilder());
        }
        this.LIZ = LIZJ();
        this.LJ = new HashMap();
    }

    public final void LIZ(Activity activity) {
        ComponentName componentName;
        if (activity != null && !activity.isFinishing()) {
            if (!FileHelper.LIZ(this.LIZLLL.getVideoPath())) {
                C20715015uz.LJIIIZ(1, "video path is not exist");
                return;
            }
            InterfaceC2222111BrK interfaceC2222111BrK = this.LIZJ;
            if (interfaceC2222111BrK != null) {
                interfaceC2222111BrK.LIZLLL(this.LIZLLL.getVideoPath());
                this.LIZJ.LIZJ(this.LIZLLL.getWidth());
                this.LIZJ.LIZIZ(this.LIZLLL.getHeight());
                this.LIZJ.setSource(this.LIZLLL.getSource());
            }
            Task.callInBackground(new ACallableS429S0100000_42(this, 11));
            if (C20715015uz.LJI(activity, activity.getPackageName())) {
                if (C20715015uz.LJII()) {
                    Bundle bundle = new Bundle();
                    bundle.putInt("video_width", this.LIZLLL.getWidth());
                    bundle.putInt("video_height", this.LIZLLL.getHeight());
                    bundle.putString("source", this.LIZLLL.getSource());
                    try {
                        GlobalProxyLancet.com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call(activity.getContentResolver(), C0I8A.LIZ, "call_plugin", "", bundle);
                        return;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.liv14.uti.liv129", "nowalser", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("notifyWallpaperService ");
                        sb.append(e.getMessage());
                        CrashlyticsWrapper.log(StringBuilderCache.release(sb));
                        C20715015uz.LJIIIZ(1, "notifyWallpaperService Unknow content uri");
                        return;
                    }
                }
                Intent intent = new Intent();
                intent.setClass(activity, AmeLiveWallpaper.class);
                intent.putExtra("video_path", this.LIZLLL.getVideoPath());
                intent.putExtra("video_width", this.LIZLLL.getWidth());
                intent.putExtra("video_height", this.LIZLLL.getHeight());
                intent.putExtra("source", this.LIZLLL.getSource());
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(activity, intent) == null) {
                    C20715015uz.LJIIIZ(1, "start livewallpaper service fail");
                    return;
                }
                return;
            }
            Intent intent2 = new Intent("android.service.wallpaper.CHANGE_LIVE_WALLPAPER");
            if (C20715015uz.LJII()) {
                componentName = new ComponentName(C0I89.LIZ, "com.ss.android.ugc.aweme.livewallpaper.AmeLiveWallpaper");
            } else {
                componentName = new ComponentName(activity.getPackageName(), AmeLiveWallpaper.class.getName());
            }
            intent2.putExtra("android.service.wallpaper.extra.LIVE_WALLPAPER_COMPONENT", componentName);
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent2, 100);
                return;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.liv14.uti.liv129", "chalivwal2pap1", "java/lang/Exception", ProfileManager.VERSION);
                DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f117af7).show();
                C20715015uz.LJIIIZ(1, "start livewallpaper activity fail");
                return;
            }
        }
        C20715015uz.LJIIIZ(1, "context is finish");
    }
}
