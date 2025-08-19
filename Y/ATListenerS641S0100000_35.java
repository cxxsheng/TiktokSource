package Y;

import X.C1406830mbW;
import X.C1771850w6G;
import X.C1771900w6L;
import X.C1772220w6r;
import X.C1772870w7u;
import X.C1774670wAo;
import X.C1775560wCF;
import X.C1795780wir;
import X.C19802412Tb;
import X.C714400RtT;
import X.C942780aX3;
import X.TextureViewSurfaceTextureListenerC1778620wHB;
import android.content.Intent;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.alligator.tools.now.camera.notes.NotesMomentAudioComponent;
import com.bytedance.alligator.tools.now.camera.recorder.NowCameraRecordEvent;
import com.bytedance.alligator.tools.now.camera.recorder.NowCameraRecorder;
import com.bytedance.alligator.tools.now.camera.shoot.NowCameraController;
import com.bytedance.alligator.tools.now.camera.shoot.NowShootViewModel;
import com.bytedance.alligator.tools.now.camera.shoot.filter.NowCameraFilterComponent;
import com.bytedance.alligator.tools.now.camera.ui.TabHost;
import com.bytedance.alligator.tools.now.camera.utils.SystemPermissionUtils;
import com.bytedance.alligator.tools.now.camera.viewmodel.NowCameraStageViewModel;
import com.bytedance.bdp.app.interactgame.biz.ui.button.InteractButton;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.locate.map.BdpMapActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scx.engine.sc.SCGameEngineProxy;
import com.bytedance.scx.engine.sc.ipc.SCXRenderProcessIpcProvider;
import com.lynx.canvas.PlatformCanvasView;
import com.minigame.merge.miniapp.map.AppbrandMapActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.api.model.MomentTabState;
import com.ss.android.ugc.aweme.closefriends.api.model.NotesMomentTab;
import com.ss.android.ugc.aweme.closefriends.api.model.NotesMomentTabChangedEvent;
import com.ss.android.ugc.aweme.closefriends.api.model.TabIndexChangeEvent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.closefriends.camera.shoot.effect.MomentFilterWidget;
import com.tt.miniapphost.AppBrandLogger;
import java.io.File;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public class ATListenerS641S0100000_35 implements View.OnTouchListener {
    public final int $t;
    public Object l0;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.$t) {
            case 0:
                return onTouch$0(this, view, motionEvent);
            case 1:
                return onTouch$1(this, view, motionEvent);
            case 2:
                return onTouch$2(this, view, motionEvent);
            case 3:
                return onTouch$3(this, view, motionEvent);
            case 4:
                return onTouch$4(this, view, motionEvent);
            case 5:
                return onTouch$5(this, view, motionEvent);
            case 6:
                return onTouch$6(this, view, motionEvent);
            case 7:
                return onTouch$7(this, view, motionEvent);
            case 8:
                return onTouch$8(this, view, motionEvent);
            case 9:
                return onTouch$9(this, view, motionEvent);
            default:
                return false;
        }
    }

    public ATListenerS641S0100000_35(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final boolean onTouch$1(ATListenerS641S0100000_35 aTListenerS641S0100000_35, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            ((NowCameraFilterComponent) aTListenerS641S0100000_35.l0).getClass();
            return false;
        }
        return false;
    }

    public static final boolean onTouch$2(ATListenerS641S0100000_35 aTListenerS641S0100000_35, View view, MotionEvent motionEvent) {
        TabHost tabHost = ((C1772220w6r) aTListenerS641S0100000_35.l0).LJ;
        if (tabHost != null) {
            tabHost.dispatchTouchEvent(motionEvent);
            return true;
        }
        return true;
    }

    public static final boolean onTouch$9(ATListenerS641S0100000_35 aTListenerS641S0100000_35, View view, MotionEvent motionEvent) {
        View view2;
        if (motionEvent.getAction() == 0 && (view2 = ((MomentFilterWidget) aTListenerS641S0100000_35.l0).h) != null) {
            C1772870w7u.LIZJ(view2);
            return false;
        }
        return false;
    }

    public static final boolean onTouch$5(ATListenerS641S0100000_35 aTListenerS641S0100000_35, View view, MotionEvent motionEvent) {
        boolean zOnTouchEvent = false;
        try {
            SCXRenderProcessIpcProvider sCXRenderProcessIpcProvider = ((SCGameEngineProxy) aTListenerS641S0100000_35.l0).LJII;
            if (sCXRenderProcessIpcProvider != null) {
                Intrinsics.checkNotNull(motionEvent);
                zOnTouchEvent = sCXRenderProcessIpcProvider.onTouchEvent(motionEvent);
                return zOnTouchEvent;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.scx.eng.sc.SCGameEngineProxy$gameViewTouchEvent$1", "oto", "java/lang/Exception", ProfileManager.VERSION);
            C19802412Tb.LIZJ("SCGameEngineProxy", "onTouchEvent", e);
        }
        return zOnTouchEvent;
    }

    public static final boolean onTouch$8(final ATListenerS641S0100000_35 aTListenerS641S0100000_35, View view, MotionEvent motionEvent) {
        ((C1774670wAo) aTListenerS641S0100000_35.l0).getClass();
        int action = motionEvent.getAction();
        if (action == 2) {
            C1774670wAo c1774670wAo = (C1774670wAo) aTListenerS641S0100000_35.l0;
            if (c1774670wAo.e) {
                c1774670wAo.e = false;
                QmiHandler.removeCallbacksAndMessages2(c1774670wAo.f, null);
            }
        } else if (action == 1) {
            ((C1774670wAo) aTListenerS641S0100000_35.l0).f.postDelayed(new Runnable() { // from class: X.0wAp
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ((C1774670wAo) this.a.l0).LIZ();
                }
            }, 2000L);
            return false;
        }
        return false;
    }

    public static final boolean onTouch$4(ATListenerS641S0100000_35 aTListenerS641S0100000_35, View view, MotionEvent motionEvent) {
        BdpMapActivity bdpMapActivity = (BdpMapActivity) aTListenerS641S0100000_35.l0;
        bdpMapActivity.getClass();
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("BdpMapActivity", "onTouch ", Integer.valueOf(motionEvent.getAction()));
        }
        if (motionEvent.getAction() == 2 && !Objects.equals(bdpMapActivity.b.getDrawable().getCurrent().getConstantState(), ContextCompat.getDrawable(bdpMapActivity, R.drawable.__res_0x7f0809dd).getConstantState())) {
            bdpMapActivity.b.setImageResource(R.drawable.__res_0x7f0809dd);
        }
        return false;
    }

    public static final boolean onTouch$6(ATListenerS641S0100000_35 aTListenerS641S0100000_35, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            view.getParent().requestDisallowInterceptTouchEvent(true);
        }
        TextureViewSurfaceTextureListenerC1778620wHB textureViewSurfaceTextureListenerC1778620wHB = (TextureViewSurfaceTextureListenerC1778620wHB) aTListenerS641S0100000_35.l0;
        Rect rect = new Rect(0, 0, ((TextureViewSurfaceTextureListenerC1778620wHB) aTListenerS641S0100000_35.l0).getWidth(), ((TextureViewSurfaceTextureListenerC1778620wHB) aTListenerS641S0100000_35.l0).getHeight());
        Rect rect2 = new Rect(0, 0, ((TextureViewSurfaceTextureListenerC1778620wHB) aTListenerS641S0100000_35.l0).getWidth(), ((TextureViewSurfaceTextureListenerC1778620wHB) aTListenerS641S0100000_35.l0).getHeight());
        PlatformCanvasView platformCanvasView = textureViewSurfaceTextureListenerC1778620wHB.j;
        if (platformCanvasView != null) {
            platformCanvasView.LIZ(motionEvent, rect, rect2);
        }
        return true;
    }

    public static final boolean onTouch$7(ATListenerS641S0100000_35 aTListenerS641S0100000_35, View view, MotionEvent motionEvent) {
        AppbrandMapActivity appbrandMapActivity = (AppbrandMapActivity) aTListenerS641S0100000_35.l0;
        appbrandMapActivity.getClass();
        AppBrandLogger.d("tmg_AppbrandMapActivity", "onTouch ", Integer.valueOf(motionEvent.getAction()));
        if (motionEvent.getAction() == 2 && !Objects.equals(appbrandMapActivity.g.getDrawable().getCurrent().getConstantState(), ResUtils.getDrawable(appbrandMapActivity, R.drawable.__res_0x7f084843).getConstantState())) {
            appbrandMapActivity.g.setImageResource(R.drawable.__res_0x7f084843);
        }
        return false;
    }

    public static final boolean onTouch$3(ATListenerS641S0100000_35 aTListenerS641S0100000_35, View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(motionEvent, "motionEvent");
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1) {
                if (Intrinsics.areEqual(((InteractButton) aTListenerS641S0100000_35.l0).LJIIJ.LJIIJ(), "longpress")) {
                    InteractButton interactButton = (InteractButton) aTListenerS641S0100000_35.l0;
                    interactButton.LIZJ.LIZ(interactButton.LJIIJ.LJIIJJI().getValue(), 0);
                    InteractButton interactButton2 = (InteractButton) aTListenerS641S0100000_35.l0;
                    interactButton2.LJII.setText(interactButton2.LJFF(true));
                } else if (Intrinsics.areEqual(((InteractButton) aTListenerS641S0100000_35.l0).LJIIJ.LJIIJ(), "click")) {
                    InteractButton interactButton3 = (InteractButton) aTListenerS641S0100000_35.l0;
                    int i = interactButton3.LJ;
                    if (i != 0) {
                        if (i == 1) {
                            interactButton3.LIZJ.LIZ(interactButton3.LJIIJ.LJIIJJI().getValue(), 0);
                            return true;
                        }
                    } else {
                        interactButton3.LIZJ.LIZ(interactButton3.LJIIJ.LJIIJJI().getValue(), 1);
                        return true;
                    }
                }
            }
        } else if (Intrinsics.areEqual(((InteractButton) aTListenerS641S0100000_35.l0).LJIIJ.LJIIJ(), "longpress")) {
            InteractButton interactButton4 = (InteractButton) aTListenerS641S0100000_35.l0;
            interactButton4.LIZJ.LIZ(interactButton4.LJIIJ.LJIIJJI().getValue(), 1);
            InteractButton interactButton5 = (InteractButton) aTListenerS641S0100000_35.l0;
            interactButton5.LJII.setText(interactButton5.LJFF(false));
            return true;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean onTouch$0(ATListenerS641S0100000_35 aTListenerS641S0100000_35, View view, MotionEvent motionEvent) {
        MomentTabState curTab;
        NotesMomentTab curTab2;
        Object value;
        String tag;
        NowCameraRecorder nowCameraRecorder;
        List<String> list;
        CopyOnWriteArrayList<Float> copyOnWriteArrayList;
        Intent intent;
        NotesMomentTab curTab3;
        MutableLiveData mutableLiveData;
        MutableLiveData<TabIndexChangeEvent> mutableLiveData2;
        TabIndexChangeEvent value2;
        MutableLiveData mutableLiveData3;
        if (view == null || motionEvent == null) {
            return false;
        }
        int action = motionEvent.getAction();
        String stringExtra = null;
        value = null;
        NowCameraRecordEvent value3 = null;
        stringExtra = null;
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    NotesMomentAudioComponent notesMomentAudioComponent = (NotesMomentAudioComponent) aTListenerS641S0100000_35.l0;
                    NowShootViewModel nowShootViewModel = notesMomentAudioComponent.g;
                    if (nowShootViewModel != null && (mutableLiveData3 = nowShootViewModel.H) != null) {
                        value3 = mutableLiveData3.getValue();
                    }
                    if (value3 == NowCameraRecordEvent.RECORDING) {
                        if (motionEvent.getRawX() >= ((Rect) notesMomentAudioComponent.f5238t.getValue()).left && motionEvent.getRawX() <= ((Rect) notesMomentAudioComponent.f5238t.getValue()).right && motionEvent.getRawY() >= ((Rect) notesMomentAudioComponent.f5238t.getValue()).top && motionEvent.getRawY() <= ((Rect) notesMomentAudioComponent.f5238t.getValue()).bottom) {
                            if (!notesMomentAudioComponent.g.B) {
                                C714400RtT.LIZIZ(notesMomentAudioComponent.o);
                            }
                            notesMomentAudioComponent.LIZLLL(true);
                            notesMomentAudioComponent.g.B = true;
                            ImageView imageView = notesMomentAudioComponent.d;
                            if (imageView != null) {
                                imageView.setImageResource(R.drawable.__res_0x7f0829c0);
                            }
                            notesMomentAudioComponent.o.setBackground(notesMomentAudioComponent.A);
                            notesMomentAudioComponent.p.setTextColor(notesMomentAudioComponent.y);
                            if (!notesMomentAudioComponent.g.A) {
                                notesMomentAudioComponent.p.setText(notesMomentAudioComponent.C);
                            }
                        } else {
                            notesMomentAudioComponent.LIZLLL(false);
                            notesMomentAudioComponent.g.B = false;
                            ImageView imageView2 = notesMomentAudioComponent.d;
                            if (imageView2 != null) {
                                imageView2.setImageResource(R.drawable.__res_0x7f0829c1);
                            }
                            notesMomentAudioComponent.o.setBackground(notesMomentAudioComponent.z);
                            notesMomentAudioComponent.p.setTextColor(notesMomentAudioComponent.x);
                            if (!notesMomentAudioComponent.g.A) {
                                notesMomentAudioComponent.p.setText(notesMomentAudioComponent.B);
                                return true;
                            }
                        }
                    }
                }
            } else {
                ((NotesMomentAudioComponent) aTListenerS641S0100000_35.l0).LJII();
                return true;
            }
        } else {
            ImageView imageView3 = ((NotesMomentAudioComponent) aTListenerS641S0100000_35.l0).d;
            if (imageView3 != null) {
                C714400RtT.LIZIZ(imageView3);
            }
            NotesMomentAudioComponent notesMomentAudioComponent2 = (NotesMomentAudioComponent) aTListenerS641S0100000_35.l0;
            NowCameraStageViewModel nowCameraStageViewModel = notesMomentAudioComponent2.h;
            if (nowCameraStageViewModel != null && (mutableLiveData2 = nowCameraStageViewModel.i) != null && (value2 = mutableLiveData2.getValue()) != null) {
                curTab = value2.getCurTab();
            } else {
                curTab = null;
            }
            if (curTab == MomentTabState.NOTES_MOMENT) {
                NotesMomentTabChangedEvent notesMomentTabChangedEvent = (NotesMomentTabChangedEvent) notesMomentAudioComponent2.h.k.getValue();
                if (notesMomentTabChangedEvent != null) {
                    curTab2 = notesMomentTabChangedEvent.getCurTab();
                } else {
                    curTab2 = null;
                }
                if (curTab2 == NotesMomentTab.AUDIO) {
                    NowShootViewModel nowShootViewModel2 = notesMomentAudioComponent2.g;
                    if (nowShootViewModel2 != null && (mutableLiveData = nowShootViewModel2.H) != null) {
                        value = mutableLiveData.getValue();
                    } else {
                        value = null;
                    }
                    if (value == NowCameraRecordEvent.IDLE) {
                        FragmentActivity fragmentActivity = notesMomentAudioComponent2.b;
                        NotesMomentTabChangedEvent notesMomentTabChangedEvent2 = (NotesMomentTabChangedEvent) notesMomentAudioComponent2.h.k.getValue();
                        if (notesMomentTabChangedEvent2 == null || (curTab3 = notesMomentTabChangedEvent2.getCurTab()) == null || (tag = curTab3.getTag()) == null) {
                            tag = "";
                        }
                        C942780aX3 c942780aX3 = new C942780aX3();
                        if (fragmentActivity != null && (intent = fragmentActivity.getIntent()) != null) {
                            stringExtra = intent.getStringExtra("enter_from");
                        }
                        c942780aX3.LIZLLL("enter_from", stringExtra);
                        c942780aX3.LIZLLL("camera_tab", "notes");
                        c942780aX3.LIZLLL("camera_subtab", tag);
                        String strLJFF = C1795780wir.LIZ().getRelationService().LJFF(fragmentActivity);
                        if (strLJFF.length() > 0) {
                            c942780aX3.LIZLLL("my_notes_cell_publish", strLJFF);
                        }
                        C1771900w6L.LIZ("voice_moment_start_recording", c942780aX3.LIZ);
                        SystemPermissionUtils systemPermissionUtils = SystemPermissionUtils.LIZ;
                        FragmentActivity context = notesMomentAudioComponent2.b;
                        Intrinsics.checkNotNullParameter(context, "context");
                        if (C1795780wir.LIZ().LJII().LJIIJ(context)) {
                            NowShootViewModel nowShootViewModel3 = notesMomentAudioComponent2.g;
                            if (nowShootViewModel3 != null && (copyOnWriteArrayList = nowShootViewModel3.z) != null) {
                                copyOnWriteArrayList.clear();
                            }
                            NowShootViewModel nowShootViewModel4 = notesMomentAudioComponent2.g;
                            if (nowShootViewModel4 != null) {
                                nowShootViewModel4.B = false;
                                nowShootViewModel4.A = false;
                            }
                            nowShootViewModel4.G.setValue(NowCameraRecordEvent.START);
                            String string = UUID.randomUUID().toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            String strLIZ = C1795780wir.LIZ().LIZ().LIZ(string);
                            File file = new File(strLIZ);
                            if (!file.exists() && !file.mkdirs()) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("file ");
                                sb.append(strLIZ);
                                sb.append(" mkdir() fail!");
                                C1771850w6G.LIZJ("NotesMoment", StringBuilderCache.release(sb));
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(strLIZ);
                            sb2.append("audio.mp4");
                            String strRelease = StringBuilderCache.release(sb2);
                            nowShootViewModel4.K = new C1406830mbW(string, strLIZ, strRelease);
                            NowCameraController nowCameraController = nowShootViewModel4.x;
                            if (nowCameraController != null && (nowCameraRecorder = nowCameraController.b) != null) {
                                C1775560wCF curUser = C1795780wir.LIZ().getAccountService().getCurUser();
                                if (curUser != null && (list = curUser.LIZIZ) != null) {
                                    CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) list);
                                }
                                int iLJJIIJZLJL = nowCameraRecorder.LJJIIJZLJL(strRelease);
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("startRecordAudio ");
                                sb3.append(iLJJIIJZLJL);
                                C1771850w6G.LJI("NotesMoment", StringBuilderCache.release(sb3));
                            }
                            nowShootViewModel4.G.setValue(NowCameraRecordEvent.RECORDING);
                            return true;
                        }
                        FragmentActivity activity = notesMomentAudioComponent2.b;
                        String string2 = notesMomentAudioComponent2.a.getString(R.string.__res_0x7f112388);
                        ALambdaS866S0100000_35 aLambdaS866S0100000_35 = new ALambdaS866S0100000_35(notesMomentAudioComponent2, 14);
                        Intrinsics.checkNotNullParameter(activity, "activity");
                        if (string2 == null) {
                            string2 = activity.getString(R.string.__res_0x7f11235c);
                            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        }
                        systemPermissionUtils.getClass();
                        SystemPermissionUtils.LJFF(activity, "android.permission.RECORD_AUDIO", string2, null, aLambdaS866S0100000_35, null);
                        return true;
                    }
                }
            }
        }
        return true;
    }
}
