package X;

import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.ec.sdk.helper.ECSPService;
import com.bytedance.android.shopping.anchorv4.dto.components.TagsScrollBoxComponent;
import com.bytedance.android.shopping.anchorv4.nav.ShareMeta;
import com.bytedance.android.shopping.anchorv4.nav.controls.ShareBtnAnimController$initShareBtnAnim$1;
import com.bytedance.android.shopping.anchorv4.nav.controls.TopRightControlsMeta;
import com.bytedance.android.shopping.anchorv4.voavhs.base.components.TagsScrollBoxComponentView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CiJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C325280CiJ implements InterfaceC317860CRh, InterfaceC325420CiX, ByteXGenericLifecycleObserver {
    public final String a;
    public final TagsScrollBoxComponentView b;
    public final TagsScrollBoxComponent c;
    public final TopRightControlsMeta d;
    public final Lifecycle e;
    public final InterfaceC325270CiI f;
    public ShareBtnAnimController$initShareBtnAnim$1 g;
    public boolean h;
    public boolean i;
    public boolean j;
    public final Calendar k = Calendar.getInstance();
    public SimpleDraweeView l;

    /* renamed from: m, reason: collision with root package name */
    public View f1464m;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_STOP) {
            onAnchorV4Stop();
        }
    }

    static {
        new Object() { // from class: X.0CQs
        };
    }

    public final boolean LIZLLL() {
        if (this.h && !this.i) {
            return true;
        }
        return false;
    }

    public final boolean LJ() {
        ShareMeta shareMeta;
        Integer shareButtonAnimation;
        TopRightControlsMeta topRightControlsMeta = this.d;
        if (topRightControlsMeta == null || (shareMeta = topRightControlsMeta.getShareMeta()) == null || (shareButtonAnimation = shareMeta.getShareButtonAnimation()) == null || shareButtonAnimation.intValue() != 1) {
            return false;
        }
        return true;
    }

    public final C321170Cbg LIZIZ() {
        if (this.a == null) {
            return new C321170Cbg(0);
        }
        try {
            Object objFromJson = GsonUtil.fromJson(ECSPService.INSTANCE.getString("action_share", "{\"day\":0}"), (Class<Object>) C321170Cbg.class);
            Intrinsics.checkNotNull(objFromJson);
            return (C321170Cbg) objFromJson;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.nav2.con28.sha60", "glocrec", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
            return new C321170Cbg(0);
        }
    }

    public final void LIZJ() {
        if (LJ() && this.h) {
            View view = this.f1464m;
            if (view != null) {
                view.setScaleX(1.0f);
                view.setScaleY(1.0f);
                view.setAlpha(1.0f);
                view.setVisibility(0);
            }
            SimpleDraweeView simpleDraweeView = this.l;
            if (simpleDraweeView != null) {
                simpleDraweeView.setVisibility(4);
            }
            InterfaceC325270CiI interfaceC325270CiI = this.f;
            if (interfaceC325270CiI != null) {
                interfaceC325270CiI.LIZ(false);
            }
            this.i = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00c6 A[SYNTHETIC] */
    @Override // X.InterfaceC325420CiX
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() {
        /*
            Method dump skipped, instructions count: 245
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C325280CiJ.LIZ():void");
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onAnchorV4Stop() {
        String str;
        boolean z;
        boolean z2;
        if (LJ()) {
            List<C325290CiK> list = LIZIZ().LIZIZ;
            ArrayList arrayList = new ArrayList();
            boolean z3 = false;
            for (C325290CiK c325290CiK : list) {
                if (Intrinsics.areEqual(c325290CiK.LIZ, this.a)) {
                    String str2 = this.a;
                    if (c325290CiK.LIZIZ) {
                        z = true;
                    } else {
                        z = this.j;
                    }
                    if (c325290CiK.LIZJ) {
                        z2 = true;
                    } else {
                        z2 = this.h;
                    }
                    arrayList.add(new C325290CiK(str2, z, z2));
                    z3 = true;
                } else {
                    arrayList.add(c325290CiK);
                }
            }
            if (!z3 && (str = this.a) != null) {
                arrayList.add(new C325290CiK(str, this.j, this.h));
            }
            try {
                ECSPService eCSPService = ECSPService.INSTANCE;
                String json = GsonUtil.toJson(new C321170Cbg(this.k.get(6), arrayList));
                Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                eCSPService.putString("action_share", json);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.nav2.con28.sha60", "recd", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
            }
        }
    }

    public final void LJFF(int i) {
        if (Intrinsics.areEqual("action_share", "action_share") && i > 1000 && !this.h) {
            this.h = true;
            ShareBtnAnimController$initShareBtnAnim$1 shareBtnAnimController$initShareBtnAnim$1 = this.g;
            if (shareBtnAnimController$initShareBtnAnim$1 != null) {
                shareBtnAnimController$initShareBtnAnim$1.invoke();
            }
        }
    }

    public C325280CiJ(String str, TagsScrollBoxComponentView tagsScrollBoxComponentView, TagsScrollBoxComponent tagsScrollBoxComponent, TopRightControlsMeta topRightControlsMeta, Lifecycle lifecycle, C326820Ckn c326820Ckn) {
        this.a = str;
        this.b = tagsScrollBoxComponentView;
        this.c = tagsScrollBoxComponent;
        this.d = topRightControlsMeta;
        this.e = lifecycle;
        this.f = c326820Ckn;
    }
}
