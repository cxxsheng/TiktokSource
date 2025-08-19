package com.bytedance.android.ec.hybrid.xelement.ecomvideo;

import X.C0O5I;
import X.C2295021Eld;
import X.C618040O5v;
import android.content.Context;
import com.bytedance.android.ec.host.api.hybrid.IECLynxHostService;
import com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.react.bridge.Callback;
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
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public final class ECLynxVideoView extends UISimpleView<IECVideoBoxView> {
    public static final C2295021Eld Companion = new Object() { // from class: X.1Eld
    };

    @LynxProp(name = "autolifecycle")
    public final void setAutoLifecycle(boolean z) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void destroy() {
        super.destroy();
        ((IECVideoBoxView) getView()).destroy();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onPropsUpdated() {
        ((IECVideoBoxView) getView()).onPropsUpdateOnce();
        super.onPropsUpdated();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxUIMethod
    public final void play() {
        IECVideoBoxView iECVideoBoxView = (IECVideoBoxView) getView();
        if (iECVideoBoxView != null) {
            IECVideoBoxView.playReal$default(iECVideoBoxView, null, 1, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECLynxVideoView(LynxContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final boolean isNotNullOrEmpty(String str) {
        if (str != null && str.length() > 0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(name = "autoplay")
    public final void setAutoPlay(boolean z) {
        ((IECVideoBoxView) getView()).setAutoPlay(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(name = "devicechangeaware")
    public final void setDeviceChangeAware(boolean z) {
        ((IECVideoBoxView) getView()).setDeviceChangeAware(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(name = "inittime")
    public final void setInitTime(int i) {
        ((IECVideoBoxView) getView()).setInitTime(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(name = "loop")
    public final void setLoop(boolean z) {
        ((IECVideoBoxView) getView()).setLoop(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(name = "loopcount")
    public final void setLoopCount(int i) {
        ((IECVideoBoxView) getView()).setLoopCount(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(name = "loopendtime")
    public final void setLoopEndTime(float f) {
        ((IECVideoBoxView) getView()).setLoopEndTime(f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(name = "loopstarttime")
    public final void setLoopStartTime(float f) {
        ((IECVideoBoxView) getView()).setLoopStartTime(f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(name = "muted")
    public final void setMuted(boolean z) {
        ((IECVideoBoxView) getView()).setMuted(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(name = "objectfit")
    public final void setObjectFit(String objectFit) {
        Intrinsics.checkNotNullParameter(objectFit, "objectFit");
        ((IECVideoBoxView) getView()).setObjectFit(objectFit);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(name = "rate")
    public final void setRate(int i) {
        ((IECVideoBoxView) getView()).setRate(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(name = "subtag")
    public final void setSubTag(String subTag) {
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        ((IECVideoBoxView) getView()).setSubTag(subTag);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(name = "tag")
    public final void setTag(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        ((IECVideoBoxView) getView()).setTag(tag);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(name = "videoheight")
    public final void setVideoHeight(int i) {
        ((IECVideoBoxView) getView()).setVideoHeight(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(name = "videowidth")
    public final void setVideoWidth(int i) {
        ((IECVideoBoxView) getView()).setVideoWidth(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(name = "volume")
    public final void setVolume(float f) {
        ((IECVideoBoxView) getView()).setVolume(f);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public IECVideoBoxView createView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        IECLynxHostService iECLynxHostService = C0O5I.LIZ;
        if (iECLynxHostService != null) {
            IECVideoBoxView eCVideoBoxView = iECLynxHostService.getECVideoBoxView(context, false);
            if (eCVideoBoxView != null) {
                eCVideoBoxView.setStateChangeReporter(new AnonymousClass1(this));
            }
            return eCVideoBoxView;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxUIMethod
    public final void enterDetail(ReadableMap readableMap) {
        HashMap<String, Object> hashMap;
        if (readableMap != null && (hashMap = readableMap.toHashMap()) != null && hashMap.containsKey("schema")) {
            ((IECVideoBoxView) getView()).enterDetail(hashMap);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(name = "log-extra")
    public final void setLogExtra(ReadableMap readableMap) {
        if (readableMap != null) {
            IECVideoBoxView iECVideoBoxView = (IECVideoBoxView) getView();
            HashMap<String, Object> hashMap = readableMap.toHashMap();
            Intrinsics.checkNotNullExpressionValue(hashMap, "toHashMap(...)");
            iECVideoBoxView.setLogExtra(hashMap);
        }
    }

    private final boolean verifyControl(String str) {
        List listSplit$default;
        if (!isNotNullOrEmpty(str) || str == null || (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"_*_"}, false, 0, 6, (Object) null)) == null || listSplit$default.size() != 3) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxUIMethod
    public final void getDuration(Callback callback) {
        int duration = ((IECVideoBoxView) getView()).getDuration();
        if (callback != null) {
            callback.invoke(0, Integer.valueOf(duration));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(name = "poster")
    public final void setPoster(Dynamic poster) {
        Intrinsics.checkNotNullParameter(poster, "poster");
        ReadableType type = poster.getType();
        if (type != null && C618040O5v.LIZ[type.ordinal()] == 1) {
            String strAsString = poster.asString();
            Intrinsics.checkNotNullExpressionValue(strAsString, "asString(...)");
            if (strAsString.length() > 0) {
                IECVideoBoxView iECVideoBoxView = (IECVideoBoxView) getView();
                String strAsString2 = poster.asString();
                Intrinsics.checkNotNullExpressionValue(strAsString2, "asString(...)");
                iECVideoBoxView.setPoster(strAsString2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(name = "src")
    public final void setSrc(Dynamic awemeStr) {
        Intrinsics.checkNotNullParameter(awemeStr, "awemeStr");
        ReadableType type = awemeStr.getType();
        if (type != null && C618040O5v.LIZ[type.ordinal()] == 1) {
            String strAsString = awemeStr.asString();
            Intrinsics.checkNotNullExpressionValue(strAsString, "asString(...)");
            if (strAsString.length() > 0) {
                IECVideoBoxView iECVideoBoxView = (IECVideoBoxView) getView();
                String strAsString2 = awemeStr.asString();
                Intrinsics.checkNotNullExpressionValue(strAsString2, "asString(...)");
                iECVideoBoxView.setSrc(strAsString2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(name = "videodata")
    public final void setVideoData(Dynamic dynamic) {
        ReadableType type;
        ReadableType type2;
        String strName = null;
        if (dynamic != null && (type2 = dynamic.getType()) != null && C618040O5v.LIZ[type2.ordinal()] == 1) {
            String strAsString = dynamic.asString();
            Intrinsics.checkNotNullExpressionValue(strAsString, "asString(...)");
            if (strAsString.length() > 0) {
                IECVideoBoxView iECVideoBoxView = (IECVideoBoxView) getView();
                String strAsString2 = dynamic.asString();
                Intrinsics.checkNotNullExpressionValue(strAsString2, "asString(...)");
                iECVideoBoxView.setVideoData(strAsString2);
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Not supported video data type: ");
        if (dynamic != null && (type = dynamic.getType()) != null) {
            strName = type.name();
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
        ((IECVideoBoxView) getView()).setBorderRadius((float[]) objectRef.element);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(name = "__control")
    public final void setControl(String str) {
        IECVideoBoxView iECVideoBoxView;
        JSONObject jSONObject;
        IECVideoBoxView iECVideoBoxView2;
        if (str != null && verifyControl(str)) {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"_*_"}, false, 0, 6, (Object) null);
            boolean z = false;
            String str2 = (String) listSplit$default.get(0);
            int iHashCode = str2.hashCode();
            if (iHashCode != 3443508) {
                if (iHashCode != 3526264) {
                    if (iHashCode == 106440182 && str2.equals("pause") && (iECVideoBoxView2 = (IECVideoBoxView) getView()) != null) {
                        iECVideoBoxView2.pause();
                        return;
                    }
                    return;
                }
                if (!str2.equals("seek")) {
                    return;
                }
                try {
                    jSONObject = new JSONObject((String) listSplit$default.get(1));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.e.hy.xe.eco40.ecl34", "secon10", "java/lang/Exception", ProfileManager.VERSION);
                    jSONObject = new JSONObject();
                }
                IECVideoBoxView iECVideoBoxView3 = (IECVideoBoxView) getView();
                if (iECVideoBoxView3 == null) {
                    return;
                }
                int iOptInt = jSONObject.optInt("position", 0);
                if (jSONObject.optInt("play") == 1) {
                    z = true;
                }
                iECVideoBoxView3.seek(iOptInt, z);
                return;
            }
            if (!str2.equals("play") || (iECVideoBoxView = (IECVideoBoxView) getView()) == null) {
                return;
            }
            IECVideoBoxView.playReal$default(iECVideoBoxView, null, 1, null);
        }
    }

    /* renamed from: com.bytedance.android.ec.hybrid.xelement.ecomvideo.ECLynxVideoView$createView$1, reason: invalid class name */
    /* loaded from: classes42.dex */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function2<String, Map<String, ? extends Object>, Unit> {
        public AnonymousClass1(Object obj) {
            super(2, obj, ECLynxVideoView.class, "setStateChangeReporter", "setStateChangeReporter(Ljava/lang/String;Ljava/util/Map;)V", 0);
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
            ((ECLynxVideoView) this.receiver).setStateChangeReporter(p0, p1);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0007  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setStateChangeReporter(java.lang.String r6, java.util.Map<java.lang.String, ? extends java.lang.Object> r7) {
        /*
            r5 = this;
            int r0 = r6.hashCode()
            switch(r0) {
                case -2068899678: goto L46;
                case -1581427716: goto L51;
                case -1433717972: goto L5c;
                case -1349867671: goto L67;
                case -1340212393: goto L70;
                case -1138330660: goto L7b;
                case -1013054029: goto L86;
                case 30726275: goto L92;
                case 238891984: goto L9e;
                case 349902743: goto Lac;
                case 569577765: goto Lb8;
                case 1492186070: goto Lc4;
                default: goto L7;
            }
        L7:
            java.lang.String r1 = ""
        L9:
            com.lynx.tasm.behavior.LynxContext r0 = r5.getLynxContext()
            if (r0 == 0) goto Ld3
            com.lynx.tasm.EventEmitter r4 = r0.getEventEmitter()
            if (r4 == 0) goto Ld3
            int r0 = r1.length()
            if (r0 <= 0) goto Ld3
            com.lynx.tasm.event.LynxDetailEvent r3 = new com.lynx.tasm.event.LynxDetailEvent
            int r0 = r5.getSign()
            r3.<init>(r0, r1)
            java.util.Set r0 = r7.entrySet()
            java.util.Iterator r2 = r0.iterator()
        L2c:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Ld0
            java.lang.Object r0 = r2.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.getValue()
            r3.addDetail(r1, r0)
            goto L2c
        L46:
            java.lang.String r0 = "onZoomChange"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L7
            java.lang.String r1 = "fullscreenchange"
            goto L9
        L51:
            java.lang.String r0 = "onProgressChange"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L7
            java.lang.String r1 = "timeupdate"
            goto L9
        L5c:
            java.lang.String r0 = "onCompleted"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L7
            java.lang.String r1 = "ended"
            goto L9
        L67:
            java.lang.String r0 = "onError"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto La8
            goto L7
        L70:
            java.lang.String r0 = "onPause"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L7
            java.lang.String r1 = "pause"
            goto L9
        L7b:
            java.lang.String r0 = "onFirstFrame"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L7
            java.lang.String r1 = "firstframe"
            goto L9
        L86:
            java.lang.String r0 = "onPlay"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L7
            java.lang.String r1 = "play"
            goto L9
        L92:
            java.lang.String r0 = "onBuffering"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L7
            java.lang.String r1 = "bufferingchange"
            goto L9
        L9e:
            java.lang.String r0 = "onPlayFailed"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto La8
            goto L7
        La8:
            java.lang.String r1 = "error"
            goto L9
        Lac:
            java.lang.String r0 = "loopEnd"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L7
            java.lang.String r1 = "loopend"
            goto L9
        Lb8:
            java.lang.String r0 = "onDeviceChange"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L7
            java.lang.String r1 = "devicechange"
            goto L9
        Lc4:
            java.lang.String r0 = "onSeeked"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L7
            java.lang.String r1 = "seek"
            goto L9
        Ld0:
            r4.sendCustomEvent(r3)
        Ld3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.hybrid.xelement.ecomvideo.ECLynxVideoView.setStateChangeReporter(java.lang.String, java.util.Map):void");
    }
}
