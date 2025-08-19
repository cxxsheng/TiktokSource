package X;

import android.app.Activity;
import android.app.Application;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.out.AVServiceImpl;
import com.ss.android.ugc.aweme.services.effect.IEffectService;
import com.ss.android.ugc.aweme.tools.mvtemplate.MvThemeData;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rju, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C708470Rju extends AbstractC708340Rjh {
    public final String LIZLLL;

    public final void LIZIZ(Object obj) {
        if (obj instanceof C708410Rjo) {
            ((C708410Rjo) obj).LJIILIIL = !TextUtils.isEmpty(this.LIZLLL);
        }
        InterfaceC708230RjW interfaceC708230RjW = this.LIZIZ;
        if (interfaceC708230RjW != null) {
            interfaceC708230RjW.LIZ(obj);
        }
    }

    @Override // X.InterfaceC708230RjW
    public final void LIZ(final Object obj) {
        Application application;
        Activity activity;
        Activity activity2;
        if (TextUtils.isEmpty(this.LIZ.LJIIJJI)) {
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
        WeakReference<Activity> weakReference = c708410Rjo.LIZIZ;
        if (weakReference != null && (activity2 = weakReference.get()) != null && activity2.isFinishing()) {
            LIZIZ(obj);
            return;
        }
        C708410Rjo c708410Rjo2 = this.LIZ;
        if (c708410Rjo2.LJII == null) {
            WeakReference<Activity> weakReference2 = c708410Rjo2.LIZIZ;
            if (weakReference2 != null && weakReference2.get() != null) {
                C708410Rjo c708410Rjo3 = this.LIZ;
                IEffectService iEffectServiceEffectService = AVServiceImpl.LIZ().effectService();
                WeakReference<Activity> weakReference3 = this.LIZ.LIZIZ;
                if (weakReference3 != null && (activity = weakReference3.get()) != null) {
                    application = activity.getApplication();
                } else {
                    application = null;
                }
                c708410Rjo3.LJII = iEffectServiceEffectService.createMvEffectPlatform(application);
            } else {
                LIZIZ(obj);
            }
        }
        C708410Rjo c708410Rjo4 = this.LIZ;
        C0GU1 c0gu1 = c708410Rjo4.LJII;
        if (c0gu1 != null) {
            String str = c708410Rjo4.LJIIJJI;
            Intrinsics.checkNotNull(str);
            c0gu1.LJIIJJI(str, null, new IFetchEffectListener() { // from class: X.0Rjx
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onStart(Effect effect) {
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(Effect effect) {
                    Effect effect2 = effect;
                    C708470Rju c708470Rju = this.LIZ;
                    Object obj2 = obj;
                    if (effect2 == null) {
                        c708470Rju.LIZIZ(obj2);
                        this.LIZ.LIZIZ(obj);
                        return;
                    }
                    c708470Rju.getClass();
                    ArrayList arrayList = new ArrayList();
                    MvThemeData mvThemeData = new MvThemeData();
                    mvThemeData.LJFF(effect2);
                    arrayList.add(mvThemeData);
                    long jLIZ = c708470Rju.LIZJ.LIZ("fetch mv panel list", "success");
                    C708410Rjo c708410Rjo5 = c708470Rju.LIZ;
                    C708160RjP c708160RjP2 = c708410Rjo5.LIZ;
                    if (c708160RjP2 != null) {
                        c708160RjP2.LIZ = (int) jLIZ;
                    }
                    c708410Rjo5.LJIILIIL = false;
                    InterfaceC708230RjW interfaceC708230RjW2 = c708470Rju.LIZIZ;
                    if (interfaceC708230RjW2 == null) {
                        return;
                    }
                    interfaceC708230RjW2.LIZ(arrayList);
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onFail(Effect effect, ExceptionResult e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    this.LIZ.LIZIZ(obj);
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C708470Rju(String panel, C708410Rjo data) {
        super(data);
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZLLL = panel;
    }
}
