package X;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxUIWrapper;
import java.lang.reflect.Method;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ptu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1533550ptu<T extends View> implements LynxUIWrapper<T> {
    public T LIZ;
    public int LIZIZ = -1;
    public InterfaceC1516830pSw LIZJ = new C1516820pSv();
    public HashMap<String, Method> LIZLLL = new HashMap<>();
    public final C1572290quO LJ;

    @Override // com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxUIWrapper
    public final void initialize() {
    }

    @Override // com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxUIWrapper
    public void onAttach() {
    }

    @Override // com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxUIWrapper
    public void onDetach() {
    }

    @Override // com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxUIWrapper
    public final void onLayoutUpdated() {
    }

    @Override // com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxUIWrapper
    public final void updateExtraData(Object obj) {
    }

    @Override // com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxUIWrapper
    public final void updateLayout(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, Rect rect) {
    }

    @Override // com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxUIWrapper
    public final void updateLayoutInfo(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, Rect rect) {
    }

    @Override // com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxUIWrapper
    public final InterfaceC1516830pSw getMPropSetter() {
        return this.LIZJ;
    }

    @Override // com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxUIWrapper
    public final HashMap<String, Method> getMUIMethods() {
        return this.LIZLLL;
    }

    @Override // com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxUIWrapper
    public final int getSign() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxUIWrapper
    public final T getMInnerView() {
        T t2 = this.LIZ;
        if (t2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInnerView");
        }
        return t2;
    }

    @Override // com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxUIWrapper
    public final void setMInnerView(T t2) {
        this.LIZ = t2;
    }

    @Override // com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxUIWrapper
    public final void setMPropSetter(InterfaceC1516830pSw interfaceC1516830pSw) {
        this.LIZJ = interfaceC1516830pSw;
    }

    @Override // com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxUIWrapper
    public final void setMUIMethods(HashMap<String, Method> map) {
        this.LIZLLL = map;
    }

    @Override // com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxUIWrapper
    public final void setSign(int i) {
        this.LIZIZ = i;
    }

    @Override // com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxUIWrapper
    public T createView(Context context) {
        return createView(context, null);
    }

    public AbstractC1533550ptu(C1572290quO c1572290quO) {
        this.LJ = c1572290quO;
    }
}
