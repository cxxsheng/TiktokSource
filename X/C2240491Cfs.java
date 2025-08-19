package X;

import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cfs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public class C2240491Cfs extends AbstractC2240451Cfo {
    public final C2240531Cfw LJII;

    @Override // X.AbstractC2240451Cfo, X.InterfaceC2240611Cg4
    public String LIZJ() {
        return "mute_strategy_for_type_notice";
    }

    @Override // X.AbstractC2240451Cfo
    public final int LJIIIIZZ() {
        return 2;
    }

    @Override // X.AbstractC2240451Cfo
    public final InterfaceC2240471Cfq LJIIIZ() {
        return this.LJII;
    }

    @Override // X.AbstractC2240451Cfo
    public final void LJI() throws Throwable {
        LJIIL(false);
    }

    @Override // X.AbstractC2240451Cfo
    public final boolean LJIIJ() {
        BaseNotice baseNotice = this.LIZLLL;
        if (baseNotice != null && baseNotice.getType() > 0) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC2240451Cfo
    public final CharSequence[] LJII() {
        boolean z;
        ArrayList arrayList = new ArrayList();
        BaseNotice baseNotice = this.LIZLLL;
        if (baseNotice != null && !baseNotice.isNoticeDisable()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            String string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f1160e4);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            arrayList.add(string);
        } else {
            String string2 = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f110fad);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            arrayList.add(string2);
        }
        arrayList.add(LJ());
        return (CharSequence[]) arrayList.toArray(new CharSequence[0]);
    }

    @Override // X.AbstractC2240451Cfo
    public final void LJFF(Boolean bool) throws Throwable {
        LJIIL(true);
    }

    public void LJIIL(boolean z) throws Throwable {
        Integer numValueOf;
        BaseNotice baseNotice = this.LIZLLL;
        if (baseNotice != null) {
            numValueOf = Integer.valueOf(baseNotice.getType());
        } else {
            numValueOf = null;
        }
        Observable<C20461814vF> observableDispatchActionByNoticeType = C158T.b.dispatchActionByNoticeType(2, GsonUtil.toJson(new C07Y2(numValueOf, Boolean.valueOf(z))));
        Intrinsics.checkNotNull(observableDispatchActionByNoticeType);
        LJIIJJI(observableDispatchActionByNoticeType);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2240491Cfs(Context context, C2241321ChD adapter) {
        super(context, adapter);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.LJII = new C2240531Cfw(context, this, adapter);
    }

    @Override // X.InterfaceC2240611Cg4
    public final void LIZIZ(BaseNotice baseNotice, List list, boolean z) {
        Integer numValueOf;
        if (baseNotice != null) {
            numValueOf = Integer.valueOf(baseNotice.getType());
        } else {
            numValueOf = null;
        }
        for (BaseNotice baseNotice2 : this.LIZIZ.getData()) {
            int type = baseNotice2.getType();
            if (numValueOf != null && numValueOf.intValue() == type) {
                baseNotice2.setNoticeDisable(z);
            }
        }
        for (BaseNotice baseNotice3 : this.LIZIZ.LIZLLL()) {
            int type2 = baseNotice3.getType();
            if (numValueOf != null && numValueOf.intValue() == type2) {
                baseNotice3.setNoticeDisable(z);
            }
        }
        this.LIZIZ.notifyDataSetChanged();
        this.LIZIZ.LJI(new C2236401CYh(baseNotice, null, z));
    }
}
