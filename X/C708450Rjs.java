package X;

import android.app.Activity;
import android.app.Application;
import com.ss.android.ugc.aweme.out.AVServiceImpl;
import com.ss.android.ugc.aweme.services.effect.IEffectService;
import com.ss.android.ugc.aweme.tools.mvtemplate.MvThemeData;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rjs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C708450Rjs extends AbstractC708340Rjh {
    public final String LIZLLL;

    @Override // X.InterfaceC708230RjW
    public final void LIZ(Object obj) {
        Activity activity;
        WeakReference<Activity> weakReference;
        Activity activity2;
        Activity activity3;
        if (!this.LIZ.LJIILIIL) {
            InterfaceC708230RjW interfaceC708230RjW = this.LIZIZ;
            if (interfaceC708230RjW != null) {
                interfaceC708230RjW.LIZ(obj);
                return;
            }
            return;
        }
        this.LIZJ.LIZIZ();
        C708410Rjo c708410Rjo = this.LIZ;
        C708160RjP c708160RjP = c708410Rjo.LIZ;
        if (c708160RjP != null) {
            c708160RjP.LJIIJ = 1;
        }
        WeakReference<Activity> weakReference2 = c708410Rjo.LIZIZ;
        Application application = null;
        if (weakReference2 != null) {
            activity = weakReference2.get();
        } else {
            activity = null;
        }
        if (activity == null || ((weakReference = this.LIZ.LIZIZ) != null && (activity3 = weakReference.get()) != null && activity3.isFinishing())) {
            long jLIZ = this.LIZJ.LIZ("fetch mv panel list", "failed.");
            C708410Rjo c708410Rjo2 = this.LIZ;
            C708160RjP c708160RjP2 = c708410Rjo2.LIZ;
            if (c708160RjP2 != null) {
                c708160RjP2.LIZ = (int) jLIZ;
                c708160RjP2.LJIIIZ = "activity is finish";
                c708160RjP2.LJIIIIZZ = 1;
            }
            InterfaceC708570Rk4 interfaceC708570Rk4 = c708410Rjo2.LIZJ;
            if (interfaceC708570Rk4 != null) {
                interfaceC708570Rk4.onFailed();
                return;
            }
            return;
        }
        C708410Rjo c708410Rjo3 = this.LIZ;
        if (c708410Rjo3.LJII == null) {
            WeakReference<Activity> weakReference3 = c708410Rjo3.LIZIZ;
            if (weakReference3 != null && weakReference3.get() != null) {
                C708410Rjo c708410Rjo4 = this.LIZ;
                IEffectService iEffectServiceEffectService = AVServiceImpl.LIZ().effectService();
                WeakReference<Activity> weakReference4 = this.LIZ.LIZIZ;
                if (weakReference4 != null && (activity2 = weakReference4.get()) != null) {
                    application = activity2.getApplication();
                }
                c708410Rjo4.LJII = iEffectServiceEffectService.createMvEffectPlatform(application);
            } else {
                long jLIZ2 = this.LIZJ.LIZ("fetch mv panel list", "failed.");
                C708410Rjo c708410Rjo5 = this.LIZ;
                C708160RjP c708160RjP3 = c708410Rjo5.LIZ;
                if (c708160RjP3 != null) {
                    c708160RjP3.LIZ = (int) jLIZ2;
                    c708160RjP3.LJIIIZ = "activity is null";
                    c708160RjP3.LJIIIIZZ = 1;
                }
                InterfaceC708570Rk4 interfaceC708570Rk42 = c708410Rjo5.LIZJ;
                if (interfaceC708570Rk42 != null) {
                    interfaceC708570Rk42.onFailed();
                }
            }
        }
        C0GU1 c0gu1 = this.LIZ.LJII;
        if (c0gu1 != null) {
            c0gu1.LJIILL(this.LIZLLL, false, new IFetchEffectChannelListener() { // from class: X.0Rjz
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener
                public final void onFail(ExceptionResult e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    C708450Rjs c708450Rjs = this.LIZ;
                    C0GU1 c0gu12 = c708450Rjs.LIZ.LJII;
                    Intrinsics.checkNotNull(c0gu12);
                    c0gu12.LJJLIIIJ(c708450Rjs.LIZLLL, new C708510Rjy(c708450Rjs));
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(EffectChannelResponse effectChannelResponse) {
                    EffectChannelResponse response = effectChannelResponse;
                    Intrinsics.checkNotNullParameter(response, "response");
                    if (!this.LIZ.LIZIZ(response)) {
                        C708450Rjs c708450Rjs = this.LIZ;
                        C0GU1 c0gu12 = c708450Rjs.LIZ.LJII;
                        Intrinsics.checkNotNull(c0gu12);
                        c0gu12.LJJLIIIJ(c708450Rjs.LIZLLL, new C708510Rjy(c708450Rjs));
                    }
                }
            });
        }
    }

    public final boolean LIZIZ(EffectChannelResponse effectChannelResponse) {
        if (effectChannelResponse != null && !C619602Nb.LIZ(effectChannelResponse.getAllCategoryEffects())) {
            ArrayList arrayList = new ArrayList();
            for (Effect effect : effectChannelResponse.getAllCategoryEffects()) {
                MvThemeData mvThemeData = new MvThemeData();
                mvThemeData.LJFF(effect);
                mvThemeData.b = effectChannelResponse.getUrlPrefix();
                arrayList.add(mvThemeData);
            }
            if (arrayList.size() <= 0) {
                long jLIZ = this.LIZJ.LIZ("fetch mv panel list", "failed.");
                C708410Rjo c708410Rjo = this.LIZ;
                C708160RjP c708160RjP = c708410Rjo.LIZ;
                if (c708160RjP != null) {
                    c708160RjP.LIZ = (int) jLIZ;
                    c708160RjP.LJIIIZ = "mv list is null";
                    c708160RjP.LJIIIIZZ = 1;
                }
                InterfaceC708570Rk4 interfaceC708570Rk4 = c708410Rjo.LIZJ;
                if (interfaceC708570Rk4 != null) {
                    interfaceC708570Rk4.onFailed();
                }
                return false;
            }
            long jLIZ2 = this.LIZJ.LIZ("fetch mv panel list", "success");
            C708160RjP c708160RjP2 = this.LIZ.LIZ;
            if (c708160RjP2 != null) {
                c708160RjP2.LIZ = (int) jLIZ2;
            }
            InterfaceC708230RjW interfaceC708230RjW = this.LIZIZ;
            if (interfaceC708230RjW != null) {
                interfaceC708230RjW.LIZ(arrayList);
            }
            return true;
        }
        long jLIZ3 = this.LIZJ.LIZ("fetch mv panel list", "failed.");
        C708160RjP c708160RjP3 = this.LIZ.LIZ;
        if (c708160RjP3 != null) {
            c708160RjP3.LIZ = (int) jLIZ3;
            c708160RjP3.LJIIIZ = "mv list is null";
            c708160RjP3.LJIIIIZZ = 1;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C708450Rjs(String panel, C708410Rjo data) {
        super(data);
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZLLL = panel;
    }
}
