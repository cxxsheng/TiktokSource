package com.bytedance.android.live.lynx.ui.replay;

import X.C942880aXD;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.replay.IReplayPlayerHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.ui.LynxUI;
import java.util.HashMap;
import kotlin.jvm.internal.ALambdaS951S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ReplayVideoLynxView extends LynxUI<C942880aXD> {
    public static final /* synthetic */ int a = 0;

    @LynxUIMethod
    public final void enterRoom() {
        ((C942880aXD) this.mView).LIZLLL();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void destroy() {
        super.destroy();
        C942880aXD c942880aXD = (C942880aXD) this.mView;
        if (c942880aXD != null) {
            c942880aXD.LJII();
        }
    }

    public ReplayVideoLynxView(LynxContext lynxContext) {
        super(lynxContext);
    }

    @LynxProp(name = "autoplay")
    public final void setAutoPlay(boolean z) {
        ((C942880aXD) this.mView).setAutoPlay(z);
    }

    @LynxProp(name = "autoshowcover")
    public final void setAutoShowCover(boolean z) {
        ((C942880aXD) this.mView).setAutoShowCover(z);
    }

    @LynxProp(name = "enablelynxenterroom")
    public final void setEnableEnterRoom(Boolean bool) {
        ((C942880aXD) this.mView).setEnableEnterRoom(bool);
    }

    @LynxProp(name = "repeat")
    public final void setLoop(boolean z) {
        ((C942880aXD) this.mView).setRepeat(z);
    }

    @LynxProp(name = "muted")
    public final void setMuted(boolean z) {
        ((C942880aXD) this.mView).setMuted(z);
    }

    @LynxProp(name = "objectfit")
    public final void setObjectFit(String objectFit) {
        Intrinsics.checkNotNullParameter(objectFit, "objectFit");
        ((C942880aXD) this.mView).setObjectFit(objectFit);
    }

    @LynxProp(name = "poster")
    public final void setPoster(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        ((C942880aXD) this.mView).setPoster(url);
    }

    @LynxProp(name = "startposition")
    public final void setStartPosition(int i) {
        ((C942880aXD) this.mView).setStartPosition(i);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public final View createView(Context context) {
        Intrinsics.checkNotNull(context);
        C942880aXD c942880aXD = new C942880aXD(context);
        c942880aXD.setEventChangeListener(new ALambdaS951S0100000_14(this, 0));
        return c942880aXD;
    }

    @LynxUIMethod
    public final void mute(ReadableMap params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ((C942880aXD) this.mView).setMuted(params.getBoolean("muted", true));
    }

    @LynxUIMethod
    public final void play(ReadableMap params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ((C942880aXD) this.mView).LJI(Long.valueOf(params.getLong("start_position", -1L)));
    }

    @LynxProp(name = "logextra")
    public final void setLogExtra(ReadableMap readableMap) {
        if (readableMap != null) {
            C942880aXD c942880aXD = (C942880aXD) this.mView;
            HashMap<String, Object> hashMap = readableMap.toHashMap();
            Intrinsics.checkNotNullExpressionValue(hashMap, "toHashMap(...)");
            c942880aXD.setLogExtra(hashMap);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @com.lynx.tasm.behavior.LynxUIMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void pause(com.lynx.react.bridge.ReadableMap r5) {
        /*
            r4 = this;
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            T extends android.view.View r3 = r4.mView
            X.0aXD r3 = (X.C942880aXD) r3
            java.lang.String r1 = "reason"
            java.lang.String r0 = ""
            java.lang.String r1 = r5.getString(r1, r0)
            r2 = 0
            if (r1 == 0) goto L24
            r3.getClass()
            java.lang.String r0 = "from_lynx"
            boolean r1 = r1.equals(r0)
            r0 = 1
            if (r1 != r0) goto L24
            boolean r0 = r3.i
            if (r0 != 0) goto L2b
        L24:
            com.bytedance.android.livesdkapi.replay.IReplayPlayerHelper r0 = r3.z
            if (r0 == 0) goto L2b
            r0.pause()
        L2b:
            r3.f2743t = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.lynx.ui.replay.ReplayVideoLynxView.pause(com.lynx.react.bridge.ReadableMap):void");
    }

    @LynxUIMethod
    public final void seek(ReadableMap params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C942880aXD c942880aXD = (C942880aXD) this.mView;
        long j = params.getLong("position", 0L);
        c942880aXD.s = params.getBoolean("shouldPlay", true);
        c942880aXD.g = j;
        IReplayPlayerHelper iReplayPlayerHelper = c942880aXD.z;
        if (iReplayPlayerHelper != null) {
            iReplayPlayerHelper.seek(j);
        }
    }

    @LynxProp(name = "episode")
    public final void setEpisode(String str) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(str, "str");
        try {
            Episode episode = (Episode) GsonHelper.get().fromJson(str, Episode.class);
            if (episode != null) {
                ((C942880aXD) this.mView).setEpisode(episode);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ly.ui.rep2.rep66", "seepi", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void updateLayout(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, Rect rect) {
        super.updateLayout(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, rect);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void updateLayoutInfo(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, Rect rect) {
        super.updateLayoutInfo(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, rect);
    }
}
