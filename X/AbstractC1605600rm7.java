package X;

import android.view.View;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.ugc.live.sdk.message.data.IMessage;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rm7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1605600rm7 implements InterfaceC1605390rlm {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public final DataCenter LIZ;
    public final View LIZIZ;
    public final View LIZJ;
    public final Integer LIZLLL;
    public final CompositeDisposable LJ;
    public boolean LJFF;
    public String LJI;
    public IMessage LJII;

    @Override // X.InterfaceC1605390rlm
    public final void LIZIZ() {
        this.LJFF = true;
    }

    @Override // X.InterfaceC1605390rlm
    public final String getIconUrl() {
        return this.LJI;
    }

    @Override // X.InterfaceC1605390rlm
    public final View getItemView() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1605390rlm
    public Integer getSubType() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1605390rlm
    public void onDestroy() {
        this.LJ.clear();
    }

    public static void LJII() {
        RxBus.LIZJ().LIZ(new Object() { // from class: X.0rlJ
        });
    }

    public final void LJFF() {
        if (this.LIZIZ.getVisibility() == 0) {
            RxBus.LIZJ().LIZ(new C1605510rly(0, 1));
        }
    }

    public final void LJI(int i) {
        if (this.LIZIZ.getVisibility() == 0) {
            RxBus.LIZJ().LIZ(new C1605510rly(i, 0));
        }
    }

    public AbstractC1605600rm7(DataCenter dataCenter, View itemView, View parentView) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.LIZ = dataCenter;
        this.LIZIZ = itemView;
        this.LIZJ = parentView;
        this.LIZLLL = 0;
        this.LJ = new CompositeDisposable();
        this.LJFF = true;
        this.LJI = "";
    }
}
