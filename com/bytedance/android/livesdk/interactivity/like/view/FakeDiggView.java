package com.bytedance.android.livesdk.interactivity.like.view;

import X.C0XNL;
import X.C1609560rsV;
import X.C1609570rsW;
import X.C1621630sBy;
import X.C1631590sS2;
import X.InterfaceC915710ZpO;
import Y.AConsumerS119S0100000_32;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Path;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.interactivity.like.barrage.DiggController;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.live.barrage.view.BarrageLayout;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* loaded from: classes27.dex */
public final class FakeDiggView extends FrameLayout implements InterfaceC915710ZpO {
    public final SparseArray<Bitmap> a;
    public final ArrayList<Integer> b;
    public final C1609570rsW c;
    public final Lazy d;
    public Disposable e;

    public final BarrageLayout getMBarrageLayout() {
        return (BarrageLayout) this.d.getValue();
    }

    @Override // X.InterfaceC915710ZpO
    public final void stop() {
        DiggController diggController = this.c.LIZ;
        if (diggController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("diggController");
            diggController = null;
        }
        diggController.LJIIJJI();
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // X.InterfaceC915710ZpO
    public final void start() {
        DiggController diggController = this.c.LIZ;
        if (diggController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("diggController");
            diggController = null;
        }
        diggController.LJIILIIL();
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
        }
        this.e = C1631590sS2.LIZIZ(0L, 250L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 803), 357));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.lik.v.FakeDiggView", "com_bytedance_android_livesdk_interactivity_like_view_FakeDiggView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FakeDiggView(Context context) throws Resources.NotFoundException {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new SparseArray<>();
        this.b = new ArrayList<>();
        this.c = new C1609570rsW(this);
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 289));
        View.inflate(context, R.layout.__res_0x7f0d3e2d, this);
        TypedArray typedArrayObtainTypedArray = context.getResources().obtainTypedArray(R.array.__res_0x7f030069);
        int length = typedArrayObtainTypedArray.length();
        for (int i = 0; i < length; i++) {
            this.b.add(Integer.valueOf(typedArrayObtainTypedArray.getResourceId(i, 0)));
        }
        typedArrayObtainTypedArray.recycle();
        C1609570rsW c1609570rsW = this.c;
        c1609570rsW.getClass();
        BarrageLayout mBarrageLayout = c1609570rsW.LIZIZ.getMBarrageLayout();
        Intrinsics.checkNotNullExpressionValue(mBarrageLayout, "access$getMBarrageLayout(...)");
        c1609570rsW.LIZ = new DiggController(mBarrageLayout, 3000);
        BarrageLayout mBarrageLayout2 = c1609570rsW.LIZIZ.getMBarrageLayout();
        DiggController diggController = c1609570rsW.LIZ;
        if (diggController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("diggController");
            diggController = null;
        }
        mBarrageLayout2.LIZIZ(diggController);
        int i2 = 0;
        do {
            Random.Default.nextInt(-20, 20);
            C1621630sBy.LIZJ(37.0f);
            float fLIZJ = C1621630sBy.LIZJ(20.0f);
            Path path = new Path();
            path.moveTo(fLIZJ, C1621630sBy.LIZJ(180.0f));
            path.quadTo(fLIZJ, C1621630sBy.LIZJ(10.0f), fLIZJ, C1621630sBy.LIZJ(30.0f));
            if (new SSettingKey<Boolean>() { // from class: X.0One
                {
                    Boolean bool = Boolean.TRUE;
                }
            }.getValue().booleanValue()) {
                DiggController diggController2 = c1609570rsW.LIZ;
                if (diggController2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("diggController");
                    diggController2 = null;
                }
                diggController2.getClass();
                C1609560rsV c1609560rsV = new C1609560rsV(diggController2.LJIILIIL, path, diggController2.LJIILJJIL);
                c1609560rsV.LJII = false;
                diggController2.LJII = false;
                c1609560rsV.LJI = false;
                diggController2.LJIILL.add(c1609560rsV);
                diggController2.LJIILIIL.LIZIZ(c1609560rsV);
            } else {
                DiggController diggController3 = c1609570rsW.LIZ;
                if (diggController3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("diggController");
                    diggController3 = null;
                }
                diggController3.LJIIZILJ(path);
            }
            i2++;
        } while (i2 < 10);
        setClipChildren(false);
    }
}
