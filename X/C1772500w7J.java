package X;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.alligator.tools.now.camera.notes.NotesMomentAudioComponent;
import com.bytedance.alligator.tools.now.camera.notes.NotesMomentPublishComponent$1;
import com.bytedance.alligator.tools.now.camera.notes.NotesMomentTextComponent;
import com.bytedance.alligator.tools.now.camera.publish.NowCameraPublishView;
import com.bytedance.alligator.tools.now.camera.publish.NowPublishViewModel;
import com.bytedance.alligator.tools.now.camera.shoot.NowShootViewModel;
import com.bytedance.alligator.tools.now.camera.shoot.NowSourceType;
import com.bytedance.alligator.tools.now.camera.ui.NotesMomentAudioBubble;
import com.bytedance.alligator.tools.now.camera.ui.NotesMomentTabHost;
import com.bytedance.alligator.tools.now.camera.viewmodel.NowCameraStageViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.loader.SmartCircleImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.api.model.NotesMomentTab;
import com.ss.android.ugc.aweme.closefriends.api.model.NotesMomentTabChangedEvent;
import com.ss.android.ugc.aweme.closefriends.api.model.TabIndexChangeEvent;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.random.Random;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* renamed from: X.0w7J, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1772500w7J implements InterfaceC1772680w7b {
    public static final float LJIJJ;
    public final Context LIZ;
    public final LifecycleOwner LIZIZ;
    public final View LIZJ;
    public final NowCameraPublishView LIZLLL;
    public final ImageView LJ;
    public final ViewGroup LJFF;
    public final NowShootViewModel LJI;
    public final NowCameraStageViewModel LJII;
    public final NowPublishViewModel LJIIIIZZ;
    public final CoroutineScope LJIIIZ;
    public final Function0<Unit> LJIIJ;
    public final Function0<Unit> LJIIJJI;
    public final Pair<Integer, Integer> LJIIL;
    public final View LJIILIIL;
    public final View LJIILJJIL;
    public final SmartCircleImageView LJIILL;
    public final NotesMomentTabHost LJIILLIIL;
    public NotesMomentTextComponent LJIIZILJ;
    public InterfaceC1772740w7h LJIJ;
    public NotesMomentAudioComponent LJIJI;

    @Override // X.InterfaceC1772680w7b
    public final void onAttachedToWindow() {
    }

    static {
        float f;
        if (FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJJ()) {
            f = 0.0f;
        } else {
            f = 35.0f;
        }
        LJIJJ = f;
    }

    @Override // X.InterfaceC1772680w7b
    public final void LIZ() {
        NotesMomentTextComponent notesMomentTextComponent = this.LJIIZILJ;
        if (notesMomentTextComponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textComponent");
            notesMomentTextComponent = null;
        }
        Job job = notesMomentTextComponent.p;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }

    @Override // X.InterfaceC1772680w7b
    public final void hide() {
        C1772870w7u.LIZLLL(this.LJFF);
        InterfaceC1772740w7h interfaceC1772740w7h = this.LJIJ;
        if (interfaceC1772740w7h == null) {
            Intrinsics.throwUninitializedPropertyAccessException("curComponent");
            interfaceC1772740w7h = null;
        }
        interfaceC1772740w7h.LIZIZ();
    }

    @Override // X.InterfaceC1772680w7b
    public final void onDetachedFromWindow() {
        NotesMomentTextComponent notesMomentTextComponent = this.LJIIZILJ;
        if (notesMomentTextComponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textComponent");
            notesMomentTextComponent = null;
        }
        Job job = notesMomentTextComponent.p;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Pair<Bitmap, String> LJ() {
        String string;
        MutableLiveData mutableLiveData;
        String str;
        NotesMomentTextComponent notesMomentTextComponent = this.LJIIZILJ;
        if (notesMomentTextComponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textComponent");
            notesMomentTextComponent = null;
        }
        if (notesMomentTextComponent.s.getMeasuredHeight() == 0) {
            C1771850w6G.LIZJ("NotesMoment", "captureContent notesMomentContentCapture has not been initialized!");
        }
        NowPublishViewModel nowPublishViewModel = notesMomentTextComponent.i;
        if (nowPublishViewModel == null || (mutableLiveData = nowPublishViewModel.v) == null || (str = (String) mutableLiveData.getValue()) == null || (string = StringsKt__StringsKt.trim((CharSequence) str).toString()) == null) {
            C1771850w6G.LIZJ("NotesMoment", "captureContent notesMomentText is empty!");
            string = "";
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(notesMomentTextComponent.s, R.id.u7i);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        C1772870w7u.LIZJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        notesMomentTextComponent.f5240t.setText(string);
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(notesMomentTextComponent.s.getMeasuredWidth(), notesMomentTextComponent.s.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        try {
            notesMomentTextComponent.s.draw(new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap));
            return TuplesKt.to(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, string);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.all1.t.now.cam1.not8.not50", "capcon2", "java/lang/Exception", ProfileManager.VERSION);
            C1771850w6G.LIZJ("NotesMoment", "captureContent fail!");
            return TuplesKt.to(null, "");
        }
    }

    @Override // X.InterfaceC1772680w7b
    public final boolean LIZJ(NowSourceType nowSourceType) {
        return CollectionsKt___CollectionsKt.contains(CollectionsKt__CollectionsKt.listOf((Object[]) new NowSourceType[]{NowSourceType.NotesPicture, NowSourceType.NotesAudio}), nowSourceType);
    }

    public final void LIZLLL(boolean z) {
        if (z) {
            ImageView imageView = this.LJ;
            if (imageView != null) {
                imageView.setAlpha(0.5f);
            }
            ImageView imageView2 = this.LJ;
            if (imageView2 != null) {
                imageView2.setEnabled(false);
                return;
            }
            return;
        }
        ImageView imageView3 = this.LJ;
        if (imageView3 != null) {
            imageView3.setAlpha(1.0f);
        }
        ImageView imageView4 = this.LJ;
        if (imageView4 == null) {
            return;
        }
        imageView4.setEnabled(true);
    }

    @Override // X.InterfaceC1772680w7b
    public final void LIZIZ(NowSourceType nowSourceType) {
        int i;
        InterfaceC1772740w7h interfaceC1772740w7h;
        View view = this.LIZJ;
        if (view != null) {
            view.setBackgroundColor(this.LJIIL.getFirst().intValue());
        } else {
            this.LJFF.setBackgroundColor(this.LJIIL.getFirst().intValue());
        }
        C1772870w7u.LJIIL(this.LJFF);
        if (nowSourceType == null) {
            i = -1;
        } else {
            i = C1772300w6z.LIZIZ[nowSourceType.ordinal()];
        }
        InterfaceC1772740w7h interfaceC1772740w7h2 = null;
        if (i != 1) {
            if (i != 2) {
                interfaceC1772740w7h = this.LJIIZILJ;
                if (interfaceC1772740w7h == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("textComponent");
                    interfaceC1772740w7h = null;
                }
            } else {
                interfaceC1772740w7h = this.LJIJI;
                if (interfaceC1772740w7h == null && (interfaceC1772740w7h = this.LJIIZILJ) == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("textComponent");
                    interfaceC1772740w7h = null;
                }
            }
        } else {
            interfaceC1772740w7h = this.LJIIZILJ;
            if (interfaceC1772740w7h == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textComponent");
                interfaceC1772740w7h = null;
            }
        }
        this.LJIJ = interfaceC1772740w7h;
        if (interfaceC1772740w7h == null) {
            Intrinsics.throwUninitializedPropertyAccessException("curComponent");
        } else {
            interfaceC1772740w7h2 = interfaceC1772740w7h;
        }
        interfaceC1772740w7h2.LIZ(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1772500w7J(Context context, FragmentActivity activity, Fragment lifecycleOwner, View view, NowCameraPublishView publishView, ImageView imageView, ViewGroup notesMomentLayout, NowShootViewModel nowShootViewModel, NowCameraStageViewModel nowCameraStageViewModel, NowPublishViewModel nowPublishViewModel, C1771650w5w c1771650w5w, CoroutineScope coroutineScope, Function0 afterKeyboardShow, Function0 afterKeyboardHide) throws Throwable {
        NotesMomentAudioBubble notesMomentAudioBubble;
        MutableLiveData mutableLiveData;
        NotesMomentTabChangedEvent notesMomentTabChangedEvent;
        float f;
        Object next;
        MutableLiveData<Boolean> mutableLiveData2;
        MutableLiveData mutableLiveData3;
        MutableLiveData mutableLiveData4;
        MutableLiveData mutableLiveData5;
        C694510R5y c694510R5y;
        MutableLiveData mutableLiveData6;
        MutableLiveData<TabIndexChangeEvent> mutableLiveData7;
        List<String> list;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(publishView, "publishView");
        Intrinsics.checkNotNullParameter(notesMomentLayout, "notesMomentLayout");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(afterKeyboardShow, "afterKeyboardShow");
        Intrinsics.checkNotNullParameter(afterKeyboardHide, "afterKeyboardHide");
        this.LIZ = context;
        this.LIZIZ = lifecycleOwner;
        this.LIZJ = view;
        this.LIZLLL = publishView;
        this.LJ = imageView;
        this.LJFF = notesMomentLayout;
        this.LJI = nowShootViewModel;
        this.LJII = nowCameraStageViewModel;
        this.LJIIIIZZ = nowPublishViewModel;
        this.LJIIIZ = coroutineScope;
        this.LJIIJ = afterKeyboardShow;
        this.LJIIJJI = afterKeyboardHide;
        Resources resources = context.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(R.array.__res_0x7f03002e);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainTypedArray, "obtainTypedArray(...)");
        TypedArray typedArrayObtainTypedArray2 = resources.obtainTypedArray(R.array.__res_0x7f03002f);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainTypedArray2, "obtainTypedArray(...)");
        int iNextInt = Random.Default.nextInt(0, 6);
        int color = typedArrayObtainTypedArray.getColor(iNextInt, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#3A7492"));
        int color2 = typedArrayObtainTypedArray2.getColor(iNextInt, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#347184"));
        typedArrayObtainTypedArray.recycle();
        typedArrayObtainTypedArray2.recycle();
        Pair<Integer, Integer> pair = TuplesKt.to(Integer.valueOf(color), Integer.valueOf(color2));
        this.LJIIL = pair;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2035, notesMomentLayout, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(notesMomentLayout, R.id.sfl);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJIILIIL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(notesMomentLayout, R.id.sfk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LJIILJJIL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(notesMomentLayout, R.id.sfg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        SmartCircleImageView smartCircleImageView = (SmartCircleImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.LJIILL = smartCircleImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(notesMomentLayout, R.id.sfs);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        NotesMomentTabHost notesMomentTabHost = (NotesMomentTabHost) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.LJIILLIIL = notesMomentTabHost;
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getMain().getImmediate(), null, new NotesMomentPublishComponent$1(this, null), 2, null);
        this.LJIIZILJ = new NotesMomentTextComponent(context, activity, lifecycleOwner, view, notesMomentLayout, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, smartCircleImageView, pair, nowCameraStageViewModel, nowPublishViewModel, coroutineScope, afterKeyboardShow, afterKeyboardHide);
        if (C1795780wir.LIZ().LJIIIIZZ().LJIJJ()) {
            this.LJIJI = new NotesMomentAudioComponent(context, activity, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, notesMomentLayout, publishView, imageView, smartCircleImageView, lifecycleOwner, coroutineScope, nowShootViewModel, nowCameraStageViewModel, nowPublishViewModel, c1771650w5w, pair);
        }
        NotesMomentTextComponent notesMomentTextComponent = this.LJIIZILJ;
        if (notesMomentTextComponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textComponent");
            notesMomentTextComponent = null;
        }
        this.LJIJ = notesMomentTextComponent;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(LJIJJ * context.getResources().getDisplayMetrics().density);
        gradientDrawable.setColor(pair.getSecond().intValue());
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(gradientDrawable);
        List<String> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf("文字");
        if (C1795780wir.LIZ().LJIIIIZZ().LJIJJ()) {
            listMutableListOf.add("语音");
        }
        if (listMutableListOf.size() == 1) {
            C1772870w7u.LIZJ(notesMomentTabHost);
        } else {
            notesMomentTabHost.getClass();
            for (String str : listMutableListOf) {
                TextView textView = new TextView(notesMomentTabHost.getContext());
                textView.setGravity(17);
                textView.setText(str);
                textView.setTextSize(1, 13.0f);
                textView.setTextColor(notesMomentTabHost.a);
                C1473905j4.LIZIZ(textView);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, notesMomentTabHost.e);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 66, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 30, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                layoutParams.gravity = 17;
                notesMomentTabHost.c.addView(textView, layoutParams);
            }
            View view2 = (View) CollectionsKt___CollectionsKt.last((List) C1772870w7u.LIZIZ(notesMomentTabHost.c));
            view2.setId(R.id.sft);
            SceneContextHookUtil.setViewInvokePoint(view2, "com.bytedance.alligator.tools.now.camera.ui.NotesMomentTabHost.addItems()");
            NowCameraStageViewModel nowCameraStageViewModel2 = this.LJII;
            NotesMomentTab curTab = (nowCameraStageViewModel2 == null || (mutableLiveData = nowCameraStageViewModel2.k) == null || (notesMomentTabChangedEvent = (NotesMomentTabChangedEvent) mutableLiveData.getValue()) == null || (curTab = notesMomentTabChangedEvent.getCurTab()) == null) ? NotesMomentTab.TEXT : curTab;
            int i = C1772300w6z.LIZ[curTab.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    NotesMomentTextComponent notesMomentTextComponent2 = this.LJIIZILJ;
                    if (notesMomentTextComponent2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("textComponent");
                        notesMomentTextComponent2 = null;
                    }
                    C1772870w7u.LIZJ(notesMomentTextComponent2.v);
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                NotesMomentAudioComponent notesMomentAudioComponent = this.LJIJI;
                if (notesMomentAudioComponent != null && (notesMomentAudioBubble = notesMomentAudioComponent.n) != null) {
                    C1772870w7u.LIZJ(notesMomentAudioBubble);
                }
            }
            notesMomentTabHost.setCurrentItem(curTab.getFlag());
            notesMomentTabHost.setOnItemChangeListener(new InterfaceC827580WRt() { // from class: X.0w7I
                @Override // X.InterfaceC827580WRt
                public final void onItemChanged(int i2) {
                    if (i2 == 0) {
                        NowCameraStageViewModel nowCameraStageViewModel3 = this.LIZ.LJII;
                        if (nowCameraStageViewModel3 != null) {
                            nowCameraStageViewModel3.j.setValue(new NotesMomentTabChangedEvent(NotesMomentTab.AUDIO, NotesMomentTab.TEXT, false));
                            return;
                        }
                        return;
                    }
                    NowCameraStageViewModel nowCameraStageViewModel4 = this.LIZ.LJII;
                    if (nowCameraStageViewModel4 == null) {
                        return;
                    }
                    nowCameraStageViewModel4.j.setValue(new NotesMomentTabChangedEvent(NotesMomentTab.TEXT, NotesMomentTab.AUDIO, false));
                }
            });
        }
        SmartCircleImageView smartCircleImageView2 = this.LJIILL;
        ViewGroup.LayoutParams layoutParams2 = smartCircleImageView2.getLayoutParams();
        if (layoutParams2 != null) {
            ConstraintLayout.LayoutParams layoutParams3 = (ConstraintLayout.LayoutParams) layoutParams2;
            if (C1795780wir.LIZ().LJIIIIZZ().LJIJJ()) {
                f = 0.5538f;
            } else {
                f = 0.623f;
            }
            layoutParams3.verticalBias = f;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartCircleImageView2, layoutParams3);
            C1775560wCF curUser = C1795780wir.LIZ().getAccountService().getCurUser();
            Iterator<T> it = ((curUser == null || (list = curUser.LIZIZ) == null) ? CollectionsKt__CollectionsKt.emptyList() : list).iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (!StringsKt__StringsKt.isBlank((String) next)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            String str2 = (String) next;
            if (str2 != null) {
                AVFrescoHelper.bindImage(this.LJIILL, str2);
            }
            LifecycleOwner lifecycleOwner2 = this.LIZIZ;
            NowCameraStageViewModel nowCameraStageViewModel3 = this.LJII;
            if (nowCameraStageViewModel3 != null && (mutableLiveData7 = nowCameraStageViewModel3.i) != null) {
                mutableLiveData7.observe(lifecycleOwner2, new C383180EtV(new ALambdaS919S0100000_35(this, 9)));
            }
            NowCameraStageViewModel nowCameraStageViewModel4 = this.LJII;
            if (nowCameraStageViewModel4 != null && (mutableLiveData6 = nowCameraStageViewModel4.k) != null) {
                mutableLiveData6.observe(lifecycleOwner2, new C383180EtV(new ALambdaS919S0100000_35(this, 10)));
            }
            NowCameraStageViewModel nowCameraStageViewModel5 = this.LJII;
            if (nowCameraStageViewModel5 != null && (c694510R5y = nowCameraStageViewModel5.f5254m) != null) {
                c694510R5y.observe(lifecycleOwner2, new C08VT() { // from class: X.0w7Q
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        if (obj != null) {
                            InterfaceC1772740w7h interfaceC1772740w7h = this.a.LJIJ;
                            if (interfaceC1772740w7h == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("curComponent");
                                interfaceC1772740w7h = null;
                            }
                            interfaceC1772740w7h.LIZ(false);
                        }
                    }
                });
            }
            NowShootViewModel nowShootViewModel2 = this.LJI;
            if (nowShootViewModel2 != null && (mutableLiveData5 = nowShootViewModel2.H) != null) {
                mutableLiveData5.observe(lifecycleOwner2, new C383180EtV(new ALambdaS919S0100000_35(this, 11)));
            }
            NowShootViewModel nowShootViewModel3 = this.LJI;
            if (nowShootViewModel3 != null && (mutableLiveData4 = nowShootViewModel3.f5248J) != null) {
                mutableLiveData4.observe(lifecycleOwner2, new C383180EtV(new ALambdaS919S0100000_35(this, 12)));
            }
            NowPublishViewModel nowPublishViewModel2 = this.LJIIIIZZ;
            if (nowPublishViewModel2 != null && (mutableLiveData3 = nowPublishViewModel2.v) != null) {
                mutableLiveData3.observe(lifecycleOwner2, new C383180EtV(new ALambdaS919S0100000_35(this, 13)));
            }
            NowPublishViewModel nowPublishViewModel3 = this.LJIIIIZZ;
            if (nowPublishViewModel3 != null && (mutableLiveData2 = nowPublishViewModel3.y) != null) {
                mutableLiveData2.observe(lifecycleOwner2, new C383180EtV(new ALambdaS919S0100000_35(this, 14)));
                return;
            }
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    }
}
