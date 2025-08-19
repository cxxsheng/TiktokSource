package com.bytedance.android.ec.adapter.impl.adapters.views;

import X.C1627800sLv;
import X.C1627880sM3;
import X.C2074007xf;
import X.InterfaceC2078907yS;
import android.view.View;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.sti.IECExternalEntryEvent;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.sti.IECExternalEntryView;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.sti.IECExternalIconModel;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.sti.IECExternalIconTemplate;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.sti.IExternalEntryEvent;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.sti.IExternalEntryView;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.sti.IExternalIconModel;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.ALambdaS969S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class IconModelAdapter<STATE> extends IExternalIconModel<STATE> {
    public final IECExternalIconModel<STATE> n;
    public final STATE o;
    public final int p;

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.sti.IExternalIconModel
    public final STATE LIZJ() {
        return this.o;
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.sti.IExternalIconModel
    public final int LIZLLL() {
        return this.p;
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.sti.IExternalIconModel
    public final void LJFF() {
        this.n.onClick();
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.n.dispose();
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.n.isDisposed();
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.sti.IExternalIconModel
    public final void onCreate() {
        this.n.onCreate();
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.sti.IExternalIconModel
    public final void onDestroy() {
        this.n.onDestroy();
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.sti.IExternalIconModel
    public final void onHideTempState() {
        this.n.onHideTempState();
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.sti.IExternalIconModel
    public final void onShowTempState(int i) {
        this.n.onShowTempState(i);
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.sti.IExternalIconModel
    public final InterfaceC2078907yS LJ(STATE state) {
        Intrinsics.checkNotNullParameter(state, "state");
        IECExternalIconTemplate viewForState = this.n.getViewForState(state);
        if (viewForState != null) {
            return C1627880sM3.LIZIZ.LIZ(viewForState);
        }
        return null;
    }

    public IconModelAdapter(IECExternalIconModel<STATE> iconModel) {
        Intrinsics.checkNotNullParameter(iconModel, "iconModel");
        this.n = iconModel;
        iconModel.injectCallStub(new ALambdaS863S0100000_32((IconModelAdapter) this, 2), new ALambdaS916S0100000_32((IconModelAdapter) this, 2), new ALambdaS916S0100000_32((IconModelAdapter) this, 3), new ALambdaS863S0100000_32((IconModelAdapter) this, 3), new ALambdaS863S0100000_32((IconModelAdapter) this, 4), new ALambdaS863S0100000_32((IconModelAdapter) this, 5), new ALambdaS863S0100000_32((IconModelAdapter) this, 6), new ALambdaS863S0100000_32((IconModelAdapter) this, 7), new Function4<Long, STATE, Long, Function1<? super Long, ? extends String>, Unit>(this) { // from class: com.bytedance.android.ec.adapter.impl.adapters.views.IconModelAdapter.9
            public final /* synthetic */ IconModelAdapter<STATE> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
                this.this$0 = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(Long l, Object obj, Long l2, Function1<? super Long, ? extends String> function1) {
                this.this$0.startCountDown(l.longValue(), obj, l2.longValue(), function1);
                return Unit.INSTANCE;
            }
        }, new ALambdaS969S0100000_32(this, 0), new ALambdaS863S0100000_32((IconModelAdapter) this, 0), new ALambdaS863S0100000_32((IconModelAdapter) this, 1), new ALambdaS916S0100000_32((IconModelAdapter) this, 1));
        this.o = iconModel.getInitialState();
        this.p = iconModel.getTypeId();
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.sti.IExternalIconModel
    public final IExternalEntryView LIZIZ(STATE state, STATE state2) {
        Intrinsics.checkNotNullParameter(state, "state");
        IECExternalEntryView entryViewForState = this.n.getEntryViewForState(state, state2);
        if (entryViewForState == null) {
            return null;
        }
        return new IExternalEntryView(entryViewForState.getView(), entryViewForState.getDisplayDuration());
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.sti.IExternalIconModel
    public void onEntryEvent(View entryView, IExternalEntryEvent event) {
        IECExternalEntryEvent iECExternalEntryEvent;
        Intrinsics.checkNotNullParameter(entryView, "entryView");
        Intrinsics.checkNotNullParameter(event, "event");
        IECExternalIconModel<STATE> iECExternalIconModel = this.n;
        int i = C1627800sLv.LIZ[event.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    iECExternalEntryEvent = IECExternalEntryEvent.End;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                iECExternalEntryEvent = IECExternalEntryEvent.Skip;
            }
        } else {
            iECExternalEntryEvent = IECExternalEntryEvent.Start;
        }
        iECExternalIconModel.onEntryEvent(entryView, iECExternalEntryEvent);
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.sti.IExternalIconModel
    public final void LIZ(Object obj, Object curState, C2074007xf c2074007xf) {
        IECExternalIconTemplate iECExternalIconTemplateLIZLLL;
        Intrinsics.checkNotNullParameter(curState, "curState");
        IECExternalIconModel<STATE> iECExternalIconModel = this.n;
        if (c2074007xf != null) {
            iECExternalIconTemplateLIZLLL = C1627880sM3.LIZIZ.LIZLLL(c2074007xf);
        } else {
            iECExternalIconTemplateLIZLLL = null;
        }
        iECExternalIconModel.applyState(obj, curState, iECExternalIconTemplateLIZLLL);
    }
}
