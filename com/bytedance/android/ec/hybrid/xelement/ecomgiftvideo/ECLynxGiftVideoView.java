package com.bytedance.android.ec.hybrid.xelement.ecomgiftvideo;

import X.C0O5I;
import X.C2295011Elc;
import X.C618030O5u;
import android.content.Context;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.ec.host.api.hybrid.IECLynxHostService;
import com.bytedance.android.ec.host.api.ui.xelement.IECGiftVideoBoxView;
import com.bytedance.common.utility.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.react.bridge.Dynamic;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.react.bridge.ReadableType;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.ui.utils.BorderRadius;
import com.lynx.tasm.behavior.ui.utils.LynxBackground;
import com.lynx.tasm.behavior.ui.view.UISimpleView;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes46.dex */
public final class ECLynxGiftVideoView extends UISimpleView<IECGiftVideoBoxView> {
    public static final C2295011Elc Companion = new Object() { // from class: X.1Elc
    };

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void destroy() {
        super.destroy();
        ((IECGiftVideoBoxView) getView()).destroy();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onPropsUpdated() {
        ((IECGiftVideoBoxView) getView()).onPropsUpdateOnce();
        super.onPropsUpdated();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxUIMethod
    public final void pause() {
        IECGiftVideoBoxView iECGiftVideoBoxView = (IECGiftVideoBoxView) getView();
        if (iECGiftVideoBoxView != null) {
            iECGiftVideoBoxView.pause();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxUIMethod
    public final void play() {
        IECGiftVideoBoxView iECGiftVideoBoxView = (IECGiftVideoBoxView) getView();
        if (iECGiftVideoBoxView != null) {
            IECGiftVideoBoxView.playReal$default(iECGiftVideoBoxView, null, 1, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxUIMethod
    public final void stop() {
        IECGiftVideoBoxView iECGiftVideoBoxView = (IECGiftVideoBoxView) getView();
        if (iECGiftVideoBoxView != null) {
            iECGiftVideoBoxView.stop();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECLynxGiftVideoView(LynxContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(name = "autoplay")
    public final void setAutoPlay(boolean z) {
        ((IECGiftVideoBoxView) getView()).setAutoPlay(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(name = "repeat")
    public final void setRepeat(boolean z) {
        ((IECGiftVideoBoxView) getView()).setLoop(z);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public IECGiftVideoBoxView createView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        IECLynxHostService iECLynxHostService = C0O5I.LIZ;
        if (iECLynxHostService != null) {
            IECGiftVideoBoxView eCGiftVideoBoxView = iECLynxHostService.getECGiftVideoBoxView(context);
            if (eCGiftVideoBoxView != null) {
                eCGiftVideoBoxView.setStateChangeReporter(new AnonymousClass1(this));
            }
            return eCGiftVideoBoxView;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxUIMethod
    public final void enterDetail(ReadableMap readableMap) {
        HashMap<String, Object> hashMap;
        if (readableMap != null && (hashMap = readableMap.toHashMap()) != null && hashMap.containsKey("schema")) {
            ((IECGiftVideoBoxView) getView()).enterDetail(hashMap);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(name = "aweme")
    public final void setAweme(ReadableMap readableMap) {
        HashMap<String, Object> hashMap;
        IECGiftVideoBoxView iECGiftVideoBoxView = (IECGiftVideoBoxView) getView();
        if (readableMap != null) {
            hashMap = readableMap.toHashMap();
        } else {
            hashMap = null;
        }
        iECGiftVideoBoxView.setAweme(GsonUtil.toJson(hashMap));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(name = "src")
    public final void setSrc(Dynamic awemeStr) {
        String strName;
        Intrinsics.checkNotNullParameter(awemeStr, "awemeStr");
        ReadableType type = awemeStr.getType();
        if (type != null && C618030O5u.LIZ[type.ordinal()] == 1) {
            String strAsString = awemeStr.asString();
            Intrinsics.checkNotNullExpressionValue(strAsString, "asString(...)");
            if (strAsString.length() > 0) {
                IECGiftVideoBoxView iECGiftVideoBoxView = (IECGiftVideoBoxView) getView();
                String strAsString2 = awemeStr.asString();
                Intrinsics.checkNotNullExpressionValue(strAsString2, "asString(...)");
                iECGiftVideoBoxView.setSrc(strAsString2);
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Not supported src type: ");
        ReadableType type2 = awemeStr.getType();
        if (type2 != null) {
            strName = type2.name();
        } else {
            strName = null;
        }
        sb.append(strName);
        Logger.w("ECLynxVideoView", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v3, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v4, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v5, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v6, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v7, types: [android.view.View] */
    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onBorderRadiusUpdated(int i) {
        BorderRadius borderRadius;
        boolean z;
        super.onBorderRadiusUpdated(i);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        LynxBackground lynxBackground = getLynxBackground();
        if (lynxBackground != null && (borderRadius = lynxBackground.getBorderRadius()) != null) {
            int paddingLeft = getView().getPaddingLeft();
            int paddingRight = getView().getPaddingRight();
            int paddingTop = getView().getPaddingTop();
            int paddingBottom = getView().getPaddingBottom();
            borderRadius.updateSize(getView().getWidth() + paddingLeft + paddingRight, getView().getHeight() + paddingTop + paddingBottom);
            float[] array = borderRadius.getArray();
            T t2 = 0;
            t2 = 0;
            if (array != null) {
                int i2 = 0;
                if (array.length == 8) {
                    z = true;
                } else {
                    z = false;
                }
                if (Boolean.valueOf(z).booleanValue()) {
                    float f = paddingLeft;
                    float f2 = paddingTop;
                    float f3 = paddingRight;
                    float f4 = paddingBottom;
                    float[] fArr = {f, f2, f3, f2, f3, f4, f, f4};
                    do {
                        array[i2] = Math.max(0.0f, array[i2] - fArr[i2]);
                        i2++;
                    } while (i2 < 8);
                    t2 = array;
                }
            }
            objectRef.element = t2;
        }
        ((IECGiftVideoBoxView) getView()).setBorderRadius((float[]) objectRef.element);
    }

    /* renamed from: com.bytedance.android.ec.hybrid.xelement.ecomgiftvideo.ECLynxGiftVideoView$createView$1, reason: invalid class name */
    /* loaded from: classes42.dex */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function2<String, Map<String, ? extends Object>, Unit> {
        public AnonymousClass1(Object obj) {
            super(2, obj, ECLynxGiftVideoView.class, "setStateChangeReporter", "setStateChangeReporter(Ljava/lang/String;Ljava/util/Map;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(String str, Map<String, ? extends Object> map) {
            invoke2(str, map);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(String p0, Map<String, ? extends Object> p1) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            Intrinsics.checkNotNullParameter(p1, "p1");
            ((ECLynxGiftVideoView) this.receiver).setStateChangeReporter(p0, p1);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:4:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setStateChangeReporter(java.lang.String r6, java.util.Map<java.lang.String, ? extends java.lang.Object> r7) {
        /*
            r5 = this;
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            int r0 = r6.hashCode()
            java.lang.String r1 = "error"
            switch(r0) {
                case -2068899678: goto L4e;
                case -1581427716: goto L59;
                case -1433717972: goto L64;
                case -1349867671: goto L6f;
                case -1340212393: goto L78;
                case -1138330660: goto L83;
                case -1013054029: goto L8e;
                case -76294882: goto L9a;
                case 30726275: goto La6;
                case 238891984: goto Lb2;
                case 569577765: goto Lbc;
                case 1492186070: goto Lc8;
                case 1521537262: goto Ld4;
                default: goto Le;
            }
        Le:
            java.lang.String r1 = ""
        L10:
            r7 = r2
        L11:
            com.lynx.tasm.behavior.LynxContext r0 = r5.getLynxContext()
            if (r0 == 0) goto Le3
            com.lynx.tasm.EventEmitter r4 = r0.getEventEmitter()
            if (r4 == 0) goto Le3
            int r0 = r1.length()
            if (r0 <= 0) goto Le3
            com.lynx.tasm.event.LynxDetailEvent r3 = new com.lynx.tasm.event.LynxDetailEvent
            int r0 = r5.getSign()
            r3.<init>(r0, r1)
            java.util.Set r0 = r7.entrySet()
            java.util.Iterator r2 = r0.iterator()
        L34:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Le0
            java.lang.Object r0 = r2.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.getValue()
            r3.addDetail(r1, r0)
            goto L34
        L4e:
            java.lang.String r0 = "onZoomChange"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto Le
            java.lang.String r1 = "fullscreenchange"
            goto L11
        L59:
            java.lang.String r0 = "onProgressChange"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto Le
            java.lang.String r1 = "timeupdate"
            goto L11
        L64:
            java.lang.String r0 = "onCompleted"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto Le
            java.lang.String r1 = "ended"
            goto L11
        L6f:
            java.lang.String r0 = "onError"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto L10
            goto Le
        L78:
            java.lang.String r0 = "onPause"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto Le
            java.lang.String r1 = "pause"
            goto L10
        L83:
            java.lang.String r0 = "onFirstFrame"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto Le
            java.lang.String r1 = "firstframe"
            goto L11
        L8e:
            java.lang.String r0 = "onPlay"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto Le
            java.lang.String r1 = "play"
            goto L10
        L9a:
            java.lang.String r0 = "onReadyDisplay"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto Le
            java.lang.String r1 = "readydisplay"
            goto L10
        La6:
            java.lang.String r0 = "onBuffering"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto Le
            java.lang.String r1 = "bufferingchange"
            goto L11
        Lb2:
            java.lang.String r0 = "onPlayFailed"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto L10
            goto Le
        Lbc:
            java.lang.String r0 = "onDeviceChange"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto Le
            java.lang.String r1 = "devicechange"
            goto L11
        Lc8:
            java.lang.String r0 = "onSeeked"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto Le
            java.lang.String r1 = "seek"
            goto L11
        Ld4:
            java.lang.String r0 = "onVideoStatus"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto Le
            java.lang.String r1 = "videostatus"
            goto L11
        Le0:
            r4.sendCustomEvent(r3)
        Le3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.hybrid.xelement.ecomgiftvideo.ECLynxGiftVideoView.setStateChangeReporter(java.lang.String, java.util.Map):void");
    }
}
