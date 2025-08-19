package X;

import android.content.res.AssetManager;
import android.os.Handler;
import com.bytedance.velivepusher.app.VeLiveVideoEffectManagerImpl;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONObject;

/* renamed from: X.1ILa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2385831ILa extends VeLiveVideoEffectManagerImpl {
    public final Handler LJ;

    @Override // com.bytedance.velivepusher.app.VeLiveVideoEffectManagerImpl, com.bytedance.velivepusher.app.VeLiveVideoEffectManagerExt
    public final void release() {
        this.LJ.post(new Runnable() { // from class: X.1ILt
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*com.bytedance.velivepusher.app.VeLiveVideoEffectManagerImpl*/.release();
            }
        });
    }

    @Override // com.bytedance.velivepusher.app.VeLiveVideoEffectManagerImpl, com.bytedance.velivepusher.app.VeLiveVideoEffectManagerExt
    public final void enableMockFace(final boolean z) {
        this.LJ.post(new Runnable() { // from class: X.1ILv
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*com.bytedance.velivepusher.app.VeLiveVideoEffectManagerImpl*/.enableMockFace(z);
            }
        });
    }

    @Override // com.bytedance.velivepusher.app.VeLiveVideoEffectManagerImpl, com.bytedance.velivepusher.app.VeLiveVideoEffectManagerExt
    public final int removeComposeNodes(final String[] strArr) {
        this.LJ.post(new Runnable() { // from class: X.1ILq
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*com.bytedance.velivepusher.app.VeLiveVideoEffectManagerImpl*/.removeComposeNodes(strArr);
            }
        });
        return 0;
    }

    @Override // com.bytedance.velivepusher.app.VeLiveVideoEffectManagerImpl, com.bytedance.velivepusher.app.VeLiveVideoEffectManagerExt
    public final void processDoubleClickEvent(final float f, final float f2) {
        this.LJ.post(new Runnable() { // from class: X.1ILj
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*com.bytedance.velivepusher.app.VeLiveVideoEffectManagerImpl*/.processDoubleClickEvent(f, f2);
            }
        });
    }

    @Override // com.bytedance.velivepusher.app.VeLiveVideoEffectManagerImpl, com.bytedance.velivepusher.app.VeLiveVideoEffectManagerExt
    public final void processLongPressEvent(final float f, final float f2) {
        this.LJ.post(new Runnable() { // from class: X.1ILi
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*com.bytedance.velivepusher.app.VeLiveVideoEffectManagerImpl*/.processLongPressEvent(f, f2);
            }
        });
    }

    @Override // com.bytedance.velivepusher.app.VeLiveVideoEffectManagerImpl, com.bytedance.velivepusher.app.VeLiveVideoEffectManagerExt
    public final void processRotationEvent(final float f, final float f2) {
        this.LJ.post(new Runnable() { // from class: X.1ILn
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*com.bytedance.velivepusher.app.VeLiveVideoEffectManagerImpl*/.processRotationEvent(f, f2);
            }
        });
    }

    @Override // com.bytedance.velivepusher.app.VeLiveVideoEffectManagerImpl, com.bytedance.velivepusher.app.VeLiveVideoEffectManagerExt
    public final void processScaleEvent(final float f, final float f2) {
        this.LJ.post(new Runnable() { // from class: X.1ILm
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*com.bytedance.velivepusher.app.VeLiveVideoEffectManagerImpl*/.processScaleEvent(f, f2);
            }
        });
    }

    @Override // com.bytedance.velivepusher.app.VeLiveVideoEffectManagerImpl, com.bytedance.velivepusher.app.VeLiveVideoEffectManagerExt
    public final void processTouchEvent(final float f, final float f2) {
        this.LJ.post(new Runnable() { // from class: X.1ILf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*com.bytedance.velivepusher.app.VeLiveVideoEffectManagerImpl*/.processTouchEvent(f, f2);
            }
        });
    }

    @Override // com.bytedance.velivepusher.app.VeLiveVideoEffectManagerImpl, com.bytedance.velivepusher.app.VeLiveVideoEffectManagerExt
    public final void setCustomEffect(final String str, final String str2) {
        this.LJ.post(new Runnable() { // from class: X.1ILu
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*com.bytedance.velivepusher.app.VeLiveVideoEffectManagerImpl*/.setCustomEffect(str, str2);
            }
        });
    }

    public C2385831ILa(C2386051ILw c2386051ILw, long j, TransmitHandler transmitHandler) {
        super(c2386051ILw, j);
        this.LJ = transmitHandler;
    }

    @Override // com.bytedance.velivepusher.app.VeLiveVideoEffectManagerImpl, com.bytedance.velivepusher.app.VeLiveVideoEffectManagerExt
    public final void appendComposeNodesWithTags(final String[] strArr, final int i, final String[] strArr2) {
        this.LJ.post(new Runnable() { // from class: X.1ILd
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*com.bytedance.velivepusher.app.VeLiveVideoEffectManagerImpl*/.appendComposeNodesWithTags(strArr, i, strArr2);
            }
        });
    }

    @Override // com.bytedance.velivepusher.app.VeLiveVideoEffectManagerImpl
    public final void onNativeInfo(final int i, final float f, final String str) {
        this.LJ.post(new Runnable() { // from class: X.1ILo
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*com.bytedance.velivepusher.app.VeLiveVideoEffectManagerImpl*/.onNativeInfo(i, f, str);
            }
        });
    }

    @Override // com.bytedance.velivepusher.app.VeLiveVideoEffectManagerImpl, com.bytedance.velivepusher.app.VeLiveVideoEffectManagerExt
    public final void processTouchDownEvent(final float f, final float f2, final int i) {
        this.LJ.post(new Runnable() { // from class: X.1ILk
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*com.bytedance.velivepusher.app.VeLiveVideoEffectManagerImpl*/.processTouchDownEvent(f, f2, i);
            }
        });
    }

    @Override // com.bytedance.velivepusher.app.VeLiveVideoEffectManagerImpl, com.bytedance.velivepusher.app.VeLiveVideoEffectManagerExt
    public final void processTouchUpEvent(final float f, final float f2, final int i) {
        this.LJ.post(new Runnable() { // from class: X.1ILl
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*com.bytedance.velivepusher.app.VeLiveVideoEffectManagerImpl*/.processTouchUpEvent(f, f2, i);
            }
        });
    }

    @Override // com.bytedance.velivepusher.app.VeLiveVideoEffectManagerImpl, com.bytedance.velivepusher.app.VeLiveVideoEffectManagerExt
    public final void setComposeNodesWithTags(final String[] strArr, final int i, final String[] strArr2) {
        this.LJ.post(new Runnable() { // from class: X.1ILc
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*com.bytedance.velivepusher.app.VeLiveVideoEffectManagerImpl*/.setComposeNodesWithTags(strArr, i, strArr2);
            }
        });
    }

    @Override // com.bytedance.velivepusher.app.VeLiveVideoEffectManagerImpl, com.bytedance.velivepusher.app.VeLiveVideoEffectManagerExt
    public final int updateComposerNodeIntensity(final String str, final String str2, final float f) {
        this.LJ.post(new Runnable() { // from class: X.1ILe
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*com.bytedance.velivepusher.app.VeLiveVideoEffectManagerImpl*/.updateComposerNodeIntensity(str, str2, f);
            }
        });
        return 0;
    }

    @Override // com.bytedance.velivepusher.app.VeLiveVideoEffectManagerImpl
    public final void onNativeEffectMessage(final int i, final long j, final long j2, final String str) {
        this.LJ.post(new Runnable() { // from class: X.1ILs
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*com.bytedance.velivepusher.app.VeLiveVideoEffectManagerImpl*/.onNativeEffectMessage(i, j, j2, str);
            }
        });
    }

    @Override // com.bytedance.velivepusher.app.VeLiveVideoEffectManagerImpl, com.bytedance.velivepusher.app.VeLiveVideoEffectManagerExt
    public final int sendEffectMsg(final int i, final int i2, final int i3, final String str) {
        this.LJ.post(new Runnable() { // from class: X.1ILr
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*com.bytedance.velivepusher.app.VeLiveVideoEffectManagerImpl*/.sendEffectMsg(i, i2, i3, str);
            }
        });
        return 0;
    }

    @Override // com.bytedance.velivepusher.app.VeLiveVideoEffectManagerImpl, com.bytedance.velivepusher.app.VeLiveVideoEffectManagerExt
    public final void processPanEvent(final float f, final float f2, final float f3, final float f4, final float f5) {
        this.LJ.post(new Runnable() { // from class: X.1ILh
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*com.bytedance.velivepusher.app.VeLiveVideoEffectManagerImpl*/.processPanEvent(f, f2, f3, f4, f5);
            }
        });
    }

    @Override // com.bytedance.velivepusher.app.VeLiveVideoEffectManagerImpl, com.bytedance.velivepusher.app.VeLiveVideoEffectManagerExt
    public final int replaceComposeNodesWithTags(final String[] strArr, final int i, final String[] strArr2, final int i2, final String[] strArr3) {
        this.LJ.post(new Runnable() { // from class: X.1ILp
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*com.bytedance.velivepusher.app.VeLiveVideoEffectManagerImpl*/.replaceComposeNodesWithTags(strArr, i, strArr2, i2, strArr3);
            }
        });
        return 0;
    }

    @Override // com.bytedance.velivepusher.app.VeLiveVideoEffectManagerImpl, com.bytedance.velivepusher.app.VeLiveVideoEffectManagerExt
    public final void processTouchEventWithTouchType(final long j, final float f, final float f2, final float f3, final float f4, final int i, final int i2) {
        this.LJ.post(new Runnable() { // from class: X.1ILg
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*com.bytedance.velivepusher.app.VeLiveVideoEffectManagerImpl*/.processTouchEventWithTouchType(j, f, f2, f3, f4, i, i2);
            }
        });
    }

    @Override // com.bytedance.velivepusher.app.VeLiveVideoEffectManagerImpl, com.bytedance.velivepusher.app.VeLiveVideoEffectManagerExt
    public final void configEffect(final JSONObject jSONObject, final String str, final int i, final int i2, final String str2, final String str3, final String str4, final AssetManager assetManager, final Object obj) {
        this.LJ.post(new Runnable() { // from class: X.1ILb
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*com.bytedance.velivepusher.app.VeLiveVideoEffectManagerImpl*/.configEffect(jSONObject, str, i, i2, str2, str3, str4, assetManager, obj);
            }
        });
    }
}
