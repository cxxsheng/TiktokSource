package X;

import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.ui.common.BulletCardView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cWZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1019360cWZ extends AbstractC1019390cWc {
    public static final /* synthetic */ int f = 0;
    public Map<Integer, View> e = new LinkedHashMap();

    @Override // X.AbstractC1019390cWc, X.C19262910Ho, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/anchor/tab/view/AnchorSelectionLynxFragment";
    }

    @Override // X.AbstractC1019390cWc, X.C19262910Ho, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "AnchorSelectionLynxFragment";
    }

    @Override // X.AbstractC1019390cWc
    public final void refresh() {
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.e.clear();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        ((BulletCardView) _$_findCachedViewById(R.id.qba)).onEnterBackground();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        ((BulletCardView) _$_findCachedViewById(R.id.qba)).onEnterForeground();
    }

    public final View _$_findCachedViewById(int i) {
        if (this.e == null) {
            this.e = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.e).get(Integer.valueOf(R.id.qba));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qba)) != null) {
                this.e.put(Integer.valueOf(R.id.qba), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.C19262910Ho, androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        Object objCreateFailure;
        String string;
        super.onActivityCreated(bundle);
        IBulletContainer iBulletContainer = (IBulletContainer) _$_findCachedViewById(R.id.qba);
        Object obj = null;
        try {
            Bundle arguments = getArguments();
            if (arguments != null) {
                string = arguments.getString("url");
            } else {
                string = null;
            }
            objCreateFailure = Uri.parse(string);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.an.tab.v.anc66", "inv", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        Uri uri = (Uri) obj;
        if (uri != null) {
            IBulletContainer.DefaultImpls.loadUri$default(iBulletContainer, uri, null, null, 6, null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1271, viewGroup, false);
    }
}
