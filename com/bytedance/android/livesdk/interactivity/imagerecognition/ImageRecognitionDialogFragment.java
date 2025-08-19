package com.bytedance.android.livesdk.interactivity.imagerecognition;

import X.C06T5;
import X.C06T6;
import X.C06WK;
import X.C0B0F;
import Y.ACListenerS41S0100000_3;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.DialogFragment;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.clearscreen.ClearScreenConst$AnimType;
import com.bytedance.android.livesdk.chatroom.clearscreen.ClearScreenConst$InteractType;
import com.bytedance.android.livesdk.chatroom.clearscreen.IClearScreenManager;
import com.bytedance.android.livesdk.chatroom.event.ToolbarClearScreenEvent;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.imagerecognition.ImageRecognitionEntry;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ImageRecognitionDialogFragment extends DialogFragment implements SceneInterface {
    public static final C06T5 Companion = new Object() { // from class: X.06T5
    };
    public View buttonCancel;
    public final C06WK clearScreenAssistant;
    public final ImageRecognitionEntry entry;
    public final Function0<Unit> onCancel;
    public long start;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/interactivity/imagerecognition/ImageRecognitionDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ImageRecognitionDialogFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.start;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageRecognitionDialog dismiss. showDuration=");
        sb.append(jCurrentTimeMillis);
        C0B0F.LIZIZ(StringBuilderCache.release(sb));
        super.onDestroy();
        IClearScreenManager inst = IClearScreenManager.Companion.getInst();
        if (inst != null) {
            inst.LIZ(this.clearScreenAssistant.getInteractType());
        }
        if (this.entry == ImageRecognitionEntry.ClearScreen) {
            RxBus.LIZJ().LIZ(new ToolbarClearScreenEvent(true, C06T6.LIZ.getValue().LIZ()));
        } else {
            RxBus.LIZJ().LIZ(new ToolbarClearScreenEvent(false, C06T6.LIZ.getValue().LIZ()));
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        C0B0F.LIZIZ("RecognitionDialog show");
        this.start = System.currentTimeMillis();
        super.onCreate(bundle);
        setStyle(0, R.style.__res_0x7f120bea);
        IClearScreenManager inst = IClearScreenManager.Companion.getInst();
        if (inst != null) {
            inst.LIZIZ(this.clearScreenAssistant);
        }
        RxBus.LIZJ().LIZ(new ToolbarClearScreenEvent(true, C06T6.LIZ.getValue().LIZ()));
    }

    public ImageRecognitionDialogFragment(ImageRecognitionEntry entry, Function0<Unit> onCancel) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        Intrinsics.checkNotNullParameter(onCancel, "onCancel");
        this.entry = entry;
        this.onCancel = onCancel;
        this.clearScreenAssistant = new C06WK() { // from class: X.06T4
            public final ClearScreenConst$InteractType LIZ = ClearScreenConst$InteractType.IMAGE_RECOGNITION_DIALOG_SHOW;

            @Override // X.C06WK
            public final boolean LIZ() {
                return false;
            }

            @Override // X.C06WK
            public final boolean LIZIZ(C1552205vh param) {
                Intrinsics.checkNotNullParameter(param, "param");
                return true;
            }

            @Override // X.C06WK
            public final void LIZJ() {
            }

            @Override // X.C06WK
            public final long LIZLLL() {
                return 300L;
            }

            @Override // X.C06WK
            public final void LJ() {
            }

            @Override // X.C06WK
            public final boolean isGlobal() {
                return false;
            }

            @Override // X.C06WK
            public final ClearScreenConst$AnimType LJFF() {
                return ClearScreenConst$AnimType.TRANS;
            }

            @Override // X.C06WK
            public final ClearScreenConst$InteractType getInteractType() {
                return this.LIZ;
            }
        };
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        setCancelable(false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.btn_cancel);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.buttonCancel = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS41S0100000_3(this, 193));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3995, viewGroup, false);
    }
}
