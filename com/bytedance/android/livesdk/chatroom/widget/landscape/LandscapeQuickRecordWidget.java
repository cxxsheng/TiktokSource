package com.bytedance.android.livesdk.chatroom.widget.landscape;

import X.AbstractC1767206pH;
import X.AbstractC1959207f9;
import X.AnonymousClass0702;
import X.C06XK;
import X.C1767306pI;
import X.C1906107Rw;
import X.InterfaceC1668106Yi;
import X.InterfaceC1772606q9;
import X.InterfaceC1959907fG;
import android.content.Intent;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl;
import com.bytedance.android.livesdkapi.depend.live.IAnchorBacktrackService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

@PlayerViewControl(key = PlayerViewControl.KEY.QuickShotRecordControl, needDynamicControl = true, type = PlayerViewControl.Type.ALPHA)
/* loaded from: classes34.dex */
public final class LandscapeQuickRecordWidget extends AbstractC1767206pH implements Observer<KVData>, InterfaceC1668106Yi, InterfaceC1959907fG {
    public static boolean j;
    public AbstractC1959207f9 a;
    public IAnchorBacktrackService b;
    public View c;
    public IRoom d;
    public boolean f;
    public Disposable i;
    public final boolean e = true;
    public final CompositeDisposable g = new CompositeDisposable();
    public final CompositeDisposable h = new CompositeDisposable();

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d408f;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // X.AbstractC1767206pH, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final void Jg() {
        j = true;
        Kg(false);
    }

    @Override // X.InterfaceC1959907fG
    public final void LLLLILI() {
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_live_quick_record_start", Boolean.TRUE);
        }
    }

    @Override // X.InterfaceC1959907fG
    public final void ff() {
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_live_quick_record_finish", Boolean.TRUE);
        }
    }

    @Override // X.InterfaceC1959907fG
    public final void k() {
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_live_quick_record_layer_hide", Boolean.FALSE);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        super.onPause();
        AbstractC1959207f9 abstractC1959207f9 = this.a;
        if (abstractC1959207f9 != null) {
            abstractC1959207f9.onStop();
        }
    }

    @Override // X.InterfaceC1959907fG
    public final void f() {
        C06XK c06xkProvideVSPlayerViewControlService;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_live_quick_record_layer_show", Boolean.TRUE);
        }
        InterfaceC1772606q9 interfaceC1772606q9LIZ = C1767306pI.LIZ();
        if (interfaceC1772606q9LIZ != null && (c06xkProvideVSPlayerViewControlService = interfaceC1772606q9LIZ.provideVSPlayerViewControlService(this.dataCenter)) != null) {
            c06xkProvideVSPlayerViewControlService.LJIIIZ(false);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        List listMutableListOf;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf("data_live_quick_record_layer_show", "data_live_quick_record_layer_hide", "data_audience_backtrace_service", "data_backtrack_service")) != null) {
            Iterator it = listMutableListOf.iterator();
            while (it.hasNext()) {
                dataCenter.removeObserver((String) it.next(), this);
            }
        }
        this.h.clear();
        AbstractC1959207f9 abstractC1959207f9 = this.a;
        if (abstractC1959207f9 != null) {
            abstractC1959207f9.j = true;
        }
        Disposable disposable = this.i;
        if (disposable != null) {
            disposable.dispose();
        }
        this.f = false;
    }

    @Override // X.InterfaceC1668106Yi
    public final boolean canControlByPlayer(PlayerViewControl.KEY key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.e;
    }

    public final void Kg(boolean z) {
        IRoomAuthStatus roomAuthStatus;
        IRoom iRoom = this.d;
        boolean z2 = false;
        if (iRoom != null && (roomAuthStatus = iRoom.getRoomAuthStatus()) != null && roomAuthStatus.enableLandscapeQuickRecord()) {
            z2 = true;
        }
        View view = null;
        if (!z2 || (!j && !this.f)) {
            View view2 = this.c;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recordBtn");
            } else {
                view = view2;
            }
            UtilityKotlinExtentionsKt.LJIJI(view);
            return;
        }
        View view3 = this.c;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recordBtn");
        } else {
            view = view3;
        }
        UtilityKotlinExtentionsKt.LJJIFFI(view, !z);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        InterfaceC1772606q9 interfaceC1772606q9LIZ;
        C06XK c06xkProvideVSPlayerViewControlService;
        InterfaceC1772606q9 interfaceC1772606q9LIZ2;
        C06XK c06xkProvideVSPlayerViewControlService2;
        KVData t2 = (KVData) obj;
        Intrinsics.checkNotNullParameter(t2, "t");
        String key = t2.getKey();
        boolean z = true;
        IAnchorBacktrackService.State state = null;
        switch (key.hashCode()) {
            case 118051045:
                if (key.equals("data_backtrack_service")) {
                    IAnchorBacktrackService iAnchorBacktrackService = this.b;
                    if (iAnchorBacktrackService != null) {
                        state = iAnchorBacktrackService.getState();
                    }
                    if (state != IAnchorBacktrackService.State.BACKTRACK_DOING) {
                        z = false;
                    }
                    Kg(z);
                    break;
                }
                break;
            case 836394094:
                if (key.equals("data_audience_backtrace_service")) {
                    IAnchorBacktrackService iAnchorBacktrackService2 = this.b;
                    if (iAnchorBacktrackService2 != null) {
                        state = iAnchorBacktrackService2.getState();
                    }
                    if (state != IAnchorBacktrackService.State.BACKTRACK_DOING) {
                        z = false;
                    }
                    Kg(z);
                    break;
                }
                break;
            case 1660640366:
                if (key.equals("data_live_quick_record_layer_hide") && (interfaceC1772606q9LIZ2 = C1767306pI.LIZ()) != null && (c06xkProvideVSPlayerViewControlService2 = interfaceC1772606q9LIZ2.provideVSPlayerViewControlService(this.dataCenter)) != null) {
                    c06xkProvideVSPlayerViewControlService2.LJIIIZ(false);
                    break;
                }
                break;
            case 1660967465:
                if (key.equals("data_live_quick_record_layer_show") && (interfaceC1772606q9LIZ = C1767306pI.LIZ()) != null && (c06xkProvideVSPlayerViewControlService = interfaceC1772606q9LIZ.provideVSPlayerViewControlService(this.dataCenter)) != null) {
                    c06xkProvideVSPlayerViewControlService.LJIIIZ(false);
                    break;
                }
                break;
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) throws IOException {
        Object obj;
        ALambdaS887S0100000_3 aLambdaS887S0100000_3 = new ALambdaS887S0100000_3(this, 718);
        if (AnonymousClass0702.LIZ()) {
            ALambdaS887S0100000_3 aLambdaS887S0100000_32 = new ALambdaS887S0100000_3(aLambdaS887S0100000_3, (Function1<? super C1906107Rw, Unit>) 716);
            MediaCodecInfo[] codecInfos = new MediaCodecList(1).getCodecInfos();
            Iterator it = ArrayIteratorKt.iterator(codecInfos);
            boolean z = true;
            while (true) {
                obj = null;
                if (!it.hasNext()) {
                    break;
                }
                MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) it.next();
                if (mediaCodecInfo.isEncoder()) {
                    String name = mediaCodecInfo.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    if (StringsKt__StringsKt.contains$default((CharSequence) name, (CharSequence) "avc", false, 2, (Object) null)) {
                        Iterator it2 = ArrayIteratorKt.iterator(mediaCodecInfo.getSupportedTypes());
                        while (it2.hasNext()) {
                            String str = (String) it2.next();
                            if (StringsKt__StringsJVMKt.equals(str, "video/avc", true)) {
                                try {
                                    MediaCodec mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType(str);
                                    Intrinsics.checkNotNullExpressionValue(mediaCodecCreateEncoderByType, "createEncoderByType(...)");
                                    mediaCodecCreateEncoderByType.release();
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.li.ch.w.qui2.qui3", "chsup1cod4", "java/lang/Exception", ProfileManager.VERSION);
                                    z = false;
                                }
                            }
                        }
                    }
                }
            }
            Iterator it3 = ArrayIteratorKt.iterator(codecInfos);
            while (it3.hasNext()) {
                MediaCodecInfo mediaCodecInfo2 = (MediaCodecInfo) it3.next();
                if (mediaCodecInfo2.isEncoder()) {
                    String name2 = mediaCodecInfo2.getName();
                    Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                    if (StringsKt__StringsKt.contains$default((CharSequence) name2, (CharSequence) "aac", false, 2, obj)) {
                        Iterator it4 = ArrayIteratorKt.iterator(mediaCodecInfo2.getSupportedTypes());
                        while (it4.hasNext()) {
                            String str2 = (String) it4.next();
                            if (StringsKt__StringsJVMKt.equals(str2, "audio/mp4a-latm", true)) {
                                try {
                                    MediaCodec mediaCodecCreateEncoderByType2 = MediaCodec.createEncoderByType(str2);
                                    Intrinsics.checkNotNullExpressionValue(mediaCodecCreateEncoderByType2, "createEncoderByType(...)");
                                    mediaCodecCreateEncoderByType2.release();
                                } catch (Exception e2) {
                                    CatcherTrace.reportThrowable(e2, "c.b.a.li.ch.w.qui2.qui3", "chsup1cod4", "java/lang/Exception", ProfileManager.VERSION);
                                    z = false;
                                }
                            }
                            obj = null;
                        }
                    }
                }
                obj = null;
            }
            aLambdaS887S0100000_32.invoke(Boolean.valueOf(z));
            return;
        }
        aLambdaS887S0100000_3.invoke(Boolean.FALSE);
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final void onActivityResult(int i, int i2, Intent intent) {
        AbstractC1959207f9 abstractC1959207f9;
        super.onActivityResult(i, i2, intent);
        if (intent != null && (abstractC1959207f9 = this.a) != null) {
            abstractC1959207f9.onActivityResult(i, i2, intent);
        }
    }
}
