package X;

import X.C0REZ;
import X.C0S0W;
import X.C0S0X;
import X.C0S0Y;
import X.C0XNL;
import X.C716270RwU;
import X.C744010T0i;
import Y.ACListenerS53S0100000_16;
import Y.AObjectS286S0100000_16;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerInputLayout;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.sticker.text.NewRecordTextStickerInputLayout;
import com.ss.android.ugc.aweme.text.view.TextRecordLayout;
import com.ss.android.ugc.aweme.view.DuxMultiStylePrompt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.vivo.push.BuildConfig;
import defpackage.v2;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS541S0200000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0REZ, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0REZ extends AbstractC687310Qqs implements InterfaceC1363420lTV, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] i;
    public TextRecordLayout a;
    public View b;
    public View c;
    public View d;
    public SmartImageView e;
    public ViewStub f;
    public View g;
    public Pair<Boolean, Boolean> h;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return null;
    }

    @Override // X.AbstractC687310Qqs
    public final String getTag() {
        return "TextRecorderScene";
    }

    @Override // X.AbstractC687310Qqs
    public final void hide() {
    }

    @Override // X.InterfaceC1363420lTV
    public final void keyBoardModify(int i2) {
    }

    @Override // com.bytedance.scene.Scene
    public final void onPause() {
        TextStickerInputLayout textStickerInputLayout;
        super.onPause();
        TextRecordLayout textRecordLayout = this.a;
        if (textRecordLayout == null) {
            return;
        }
        textRecordLayout.LIZIZ();
        TextRecordLayout textRecordLayout2 = this.a;
        if (textRecordLayout2 != null && (textStickerInputLayout = textRecordLayout2.B) != null) {
            textStickerInputLayout.LIZJ();
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0REZ.class, "textApiComponent", "getTextApiComponent()Lcom/ss/android/ugc/aweme/text/TextApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C0REZ.class, "exitApiComponent", "getExitApiComponent()Lcom/ss/android/ugc/gamora/recorder/exit/ExitApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        i = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public final EventMapBuilder LLJJJ() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("creation_id", (String) null);
        eventMapBuilderNewBuilder.appendParam("shoot_way", (String) null);
        eventMapBuilderNewBuilder.appendParam("content_type", "text");
        eventMapBuilderNewBuilder.appendParam("tab_name", "text");
        eventMapBuilderNewBuilder.appendParam("enter_from", "text_edit_page");
        return eventMapBuilderNewBuilder;
    }

    public final void LLJJJIL() {
        GenericDraweeHierarchy hierarchy;
        C696660REf c696660REfLIZJ = C696720REl.LJ.LIZJ();
        if (c696660REfLIZJ.LIZ) {
            int[] iArr = c696660REfLIZJ.LIZIZ;
            if (iArr != null && iArr.length > 2) {
                View view = this.d;
                if (view != null) {
                    view.setVisibility(0);
                }
                SmartImageView smartImageView = this.e;
                if (smartImageView != null) {
                    smartImageView.setVisibility(4);
                }
                View view2 = this.d;
                if (view2 != null) {
                    view2.setBackgroundColor(0);
                }
                View view3 = this.d;
                if (view3 != null) {
                    C0QZ3 c0qz3 = new C0QZ3();
                    c0qz3.LIZLLL(0);
                    GradientDrawable.Orientation o = GradientDrawable.Orientation.TR_BL;
                    Intrinsics.checkNotNullParameter(o, "o");
                    c0qz3.LJIIIZ = o;
                    int[] colors = c696660REfLIZJ.LIZIZ;
                    Intrinsics.checkNotNull(colors);
                    Intrinsics.checkNotNullParameter(colors, "colors");
                    c0qz3.LIZJ = colors;
                    view3.setBackground(c0qz3.LIZ());
                    return;
                }
                return;
            }
            return;
        }
        String str = c696660REfLIZJ.LIZLLL;
        if (str == null || str.length() == 0) {
            return;
        }
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(c696660REfLIZJ.LIZLLL));
        SmartImageView smartImageView2 = this.e;
        if (smartImageView2 != null && (hierarchy = smartImageView2.getHierarchy()) != null) {
            hierarchy.setFadeDuration(0);
        }
        SmartImageView smartImageView3 = this.e;
        if (smartImageView3 != null) {
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestBuilderNewBuilderWithSource.build());
            smartImageView3.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
        }
        SmartImageView smartImageView4 = this.e;
        if (smartImageView4 != null) {
            smartImageView4.setVisibility(0);
        }
        View view4 = this.d;
        if (view4 == null) {
            return;
        }
        view4.setVisibility(4);
    }

    @Override // X.AbstractC687310Qqs
    public final void show() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i2;
        int i3;
        ViewGroup.LayoutParams layoutParams2;
        C689040Qtf<Pair<Boolean, Boolean>> c689040QtfRw;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ImageView imageView;
        C705340Rer<Boolean> textBgChangeEvent;
        C694510R5y<Boolean> enterEditViewEvent;
        C694510R5y<Boolean> textRecordFinishEvent;
        C694510R5y<Boolean> stickerShowEvent;
        if (this.g == null) {
            ViewStub viewStub = this.f;
            if (viewStub == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewStub");
                viewStub = null;
            }
            View viewInflate = viewStub.inflate();
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            this.g = viewInflate;
            this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._0c9_res_0x7f0aabe4);
            this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._0c__res_0x7f0aabe5);
            this.e = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._0c__res_0x7f0aabe6);
            TextRecordLayout textRecordLayout = (TextRecordLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._0c8_res_0x7f0aabe3);
            this.a = textRecordLayout;
            if (textRecordLayout != null) {
                textRecordLayout.setMFragment(null);
            }
            Activity activity = getActivity();
            Intrinsics.checkNotNull(activity);
            new C1363400lTT(activity, null, null);
            C696720REl c696720REl = C696720REl.LJ;
            int i4 = c696720REl.LIZJ;
            if (i4 != -1) {
                c696720REl.LIZIZ = i4;
                if (i4 >= c696720REl.LIZ.size()) {
                    c696720REl.LIZIZ = 0;
                }
                c696720REl.LIZJ = -1;
                String str = c696720REl.LIZJ().LIZLLL;
                if (str != null) {
                    Fresco.getImagePipeline().prefetchToBitmapCache(ImageRequestBuilder.newBuilderWithSource(Uri.parse(str)).build(), null);
                }
                LLJJJIL();
                TextRecordLayout textRecordLayout2 = this.a;
                if (textRecordLayout2 != null && (stickerShowEvent = textRecordLayout2.getStickerShowEvent()) != null) {
                    stickerShowEvent.observe(SceneExtensionsKt.LJ(this), new AObjectS286S0100000_16(this, BuildConfig.VERSION_CODE));
                }
                TextRecordLayout textRecordLayout3 = this.a;
                if (textRecordLayout3 != null && (textRecordFinishEvent = textRecordLayout3.getTextRecordFinishEvent()) != null) {
                    textRecordFinishEvent.observe(SceneExtensionsKt.LJ(this), new AObjectS286S0100000_16(this, 505));
                }
                TextRecordLayout textRecordLayout4 = this.a;
                if (textRecordLayout4 != null && (enterEditViewEvent = textRecordLayout4.getEnterEditViewEvent()) != null) {
                    enterEditViewEvent.observe(SceneExtensionsKt.LJ(this), new AObjectS286S0100000_16(this, 506));
                }
                TextRecordLayout textRecordLayout5 = this.a;
                if (textRecordLayout5 != null && (textBgChangeEvent = textRecordLayout5.getTextBgChangeEvent()) != null) {
                    textBgChangeEvent.observe(SceneExtensionsKt.LJ(this), new AObjectS286S0100000_16(this, 507));
                    throw null;
                }
                throw null;
            }
            throw null;
        }
        final TextRecordLayout textRecordLayout6 = this.a;
        if (textRecordLayout6 != null && textRecordLayout6.B == null) {
            LayoutInflater.from(textRecordLayout6.getContext()).inflate(R.layout.__res_0x7f0d2135, textRecordLayout6);
            ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(textRecordLayout6, R.id._0e__res_0x7f0aac38);
            InterfaceC721330SBc interfaceC721330SBcLJJJLIIL = C2268221DjV.LIZ().LJJJLIIL();
            Context context = textRecordLayout6.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            NewRecordTextStickerInputLayout newRecordTextStickerInputLayoutLJ = interfaceC721330SBcLJJJLIIL.LJ(C740940SvB.LIZ, context);
            Intrinsics.checkNotNull(newRecordTextStickerInputLayoutLJ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.editSticker.text.view.TextStickerInputLayout");
            textRecordLayout6.B = newRecordTextStickerInputLayoutLJ;
            if (newRecordTextStickerInputLayoutLJ != null) {
                newRecordTextStickerInputLayoutLJ.setVisibility(8);
            }
            final TextStickerInputLayout textStickerInputLayout = textRecordLayout6.B;
            if (textStickerInputLayout != null) {
                textStickerInputLayout.x.setVisibility(8);
                textStickerInputLayout.d.addTextChangedListener(new TextWatcher() { // from class: X.0REc
                    @Override // android.text.TextWatcher
                    public final void beforeTextChanged(CharSequence charSequence, int i5, int i6, int i7) {
                    }

                    @Override // android.text.TextWatcher
                    public final void onTextChanged(CharSequence charSequence, int i5, int i6, int i7) {
                    }

                    @Override // android.text.TextWatcher
                    public final void afterTextChanged(Editable editable) {
                        if (TextUtils.isEmpty(editable.toString())) {
                            textStickerInputLayout.LJIILLIIL(false);
                        } else {
                            textStickerInputLayout.LJIILLIIL(true);
                        }
                    }
                });
            }
            TextStickerInputLayout textStickerInputLayout2 = textRecordLayout6.B;
            if (textStickerInputLayout2 != null) {
                textStickerInputLayout2.F = false;
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) textStickerInputLayout2.c.getLayoutParams();
                marginLayoutParams3.topMargin = 0;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textStickerInputLayout2.c, marginLayoutParams3);
            }
            viewGroup.addView(textRecordLayout6.B, new FrameLayout.LayoutParams(-1, -1));
            textRecordLayout6.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(textRecordLayout6, R.id.kog);
            textRecordLayout6.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(textRecordLayout6, R.id.bys);
            textRecordLayout6.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(textRecordLayout6, R.id.bxb);
            textRecordLayout6.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(textRecordLayout6, R.id.bxa);
            textRecordLayout6.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(textRecordLayout6, R.id.byp);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(textRecordLayout6, R.id.d7__res_0x7f0a1f80);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(textRecordLayout6, R.id.byp);
            textRecordLayout6.k = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
            }
            TextView textView = textRecordLayout6.e;
            if (textView != null) {
                textView.setAlpha(0.5f);
            }
            TextView textView2 = textRecordLayout6.e;
            if (textView2 != null) {
                textView2.getAlpha();
            }
            textRecordLayout6.getClass();
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(textRecordLayout6, R.id.eu9);
            textRecordLayout6.l = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(0);
            }
            View view = textRecordLayout6.l;
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new AbstractViewOnClickListenerC693200R0x() { // from class: X.0REb
                    @Override // X.AbstractViewOnClickListenerC693200R0x
                    public final void LIZ(View v) {
                        Intrinsics.checkNotNullParameter(v, "v");
                        TextView textView3 = textRecordLayout6.e;
                        if (textView3 != null && textView3.getVisibility() == 0) {
                            textRecordLayout6.setEnterMethod("click_next_button");
                            textRecordLayout6.v.LJI(Boolean.TRUE);
                        } else {
                            textRecordLayout6.u.LJI(Boolean.TRUE);
                        }
                    }
                });
            }
            View view2 = textRecordLayout6.l;
            if ((view2 instanceof ImageView) && (imageView = (ImageView) view2) != null) {
                imageView.setImageResource(R.drawable.__res_0x7f082a72);
            }
            View view3 = textRecordLayout6.l;
            if (view3 != null) {
                layoutParams2 = view3.getLayoutParams();
            } else {
                layoutParams2 = null;
            }
            if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                int iLIZ = C423810Gcq.LIZ(95.0d);
                marginLayoutParams2.width = iLIZ;
                marginLayoutParams2.height = iLIZ;
                marginLayoutParams2.bottomMargin = C423810Gcq.LIZ(13.0d);
                View view4 = textRecordLayout6.l;
                if (view4 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view4, marginLayoutParams2);
                }
            }
            InterfaceC684500QmL interfaceC684500QmL = textRecordLayout6.F;
            if (interfaceC684500QmL != null && (c689040QtfRw = interfaceC684500QmL.rw()) != null) {
                c689040QtfRw.observe(C680520Qfv.LIZ(textRecordLayout6), new AObjectS286S0100000_16(textRecordLayout6, 900));
            }
            textRecordLayout6.a = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(textRecordLayout6, R.id.bxe);
            textRecordLayout6.b = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(textRecordLayout6, R.id.bxw);
            textRecordLayout6.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(textRecordLayout6, R.id.byu);
            textRecordLayout6.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(textRecordLayout6, R.id.byw);
            View view5 = textRecordLayout6.i;
            if (view5 != null) {
                C0QZ3 c0qz3 = new C0QZ3();
                c0qz3.LIZLLL(1);
                c0qz3.LJ(-1, (int) UIUtils.dip2Px(textRecordLayout6.getContext(), 2.0f));
                c0qz3.LIZIZ(ViewCompat.MEASURED_SIZE_MASK);
                view5.setBackground(c0qz3.LIZ());
            }
            TextStickerInputLayout textStickerInputLayout3 = textRecordLayout6.B;
            if (textStickerInputLayout3 != null) {
                textStickerInputLayout3.setBgColorChangeListener(new InterfaceC696710REk() { // from class: X.0REa
                    @Override // X.InterfaceC696710REk
                    public final void onChange() {
                        TextRecordLayout textRecordLayout7 = textRecordLayout6;
                        View view6 = textRecordLayout7.d;
                        if (view6 != null) {
                            view6.setBackgroundColor(0);
                        }
                        View view7 = textRecordLayout7.d;
                        if (view7 != null) {
                            C0QZ3 c0qz32 = new C0QZ3();
                            c0qz32.LIZLLL(0);
                            GradientDrawable.Orientation o = GradientDrawable.Orientation.TR_BL;
                            Intrinsics.checkNotNullParameter(o, "o");
                            c0qz32.LJIIIZ = o;
                            int[] colors = C696680REh.LIZIZ().LIZ().LIZ;
                            Intrinsics.checkNotNullExpressionValue(colors, "colors");
                            c0qz32.LIZJ = colors;
                            view7.setBackground(c0qz32.LIZ());
                        }
                        View view8 = textRecordLayout7.h;
                        if (view8 != null) {
                            C0QZ3 c0qz33 = new C0QZ3();
                            c0qz33.LIZLLL(1);
                            GradientDrawable.Orientation o2 = GradientDrawable.Orientation.TR_BL;
                            Intrinsics.checkNotNullParameter(o2, "o");
                            c0qz33.LJIIIZ = o2;
                            int[] colors2 = C696680REh.LIZIZ().LIZ().LIZ;
                            Intrinsics.checkNotNullExpressionValue(colors2, "colors");
                            c0qz33.LIZJ = colors2;
                            view8.setBackground(c0qz33.LIZ());
                        }
                        TextView textView3 = textRecordLayout7.e;
                        if (textView3 != null) {
                            textView3.setTextColor(C696680REh.LIZIZ().LIZ().LIZJ);
                        }
                        textRecordLayout7.s.LJI(Boolean.FALSE);
                        C696650REe c696650REe = textRecordLayout7.C;
                        c696650REe.LIZ.storeInt("select_color_index", C696680REh.LIZIZ().LIZIZ);
                    }
                });
            }
            View view6 = textRecordLayout6.j;
            if (view6 != null) {
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view6, new View.OnTouchListener() { // from class: X.07hT
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view7, MotionEvent motionEvent) {
                        int action = motionEvent.getAction();
                        if (action != 0) {
                            if (action != 1 && action != 3) {
                                return false;
                            }
                            Intrinsics.checkNotNull(view7);
                            C1973507hS.LIZ(view7, false);
                            return false;
                        }
                        Intrinsics.checkNotNull(view7);
                        C1973507hS.LIZ(view7, true);
                        return false;
                    }
                });
            }
            View view7 = textRecordLayout6.k;
            if (view7 != null) {
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view7, new View.OnTouchListener() { // from class: X.07hT
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view72, MotionEvent motionEvent) {
                        int action = motionEvent.getAction();
                        if (action != 0) {
                            if (action != 1 && action != 3) {
                                return false;
                            }
                            Intrinsics.checkNotNull(view72);
                            C1973507hS.LIZ(view72, false);
                            return false;
                        }
                        Intrinsics.checkNotNull(view72);
                        C1973507hS.LIZ(view72, true);
                        return false;
                    }
                });
            }
            textRecordLayout6.LIZ(false);
            View view8 = textRecordLayout6.k;
            if (view8 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view8, new ACListenerS53S0100000_16(textRecordLayout6, 175));
            }
            TextStickerInputLayout textStickerInputLayout4 = textRecordLayout6.B;
            if (textStickerInputLayout4 != null) {
                textStickerInputLayout4.setTextStickerUpdateListener(new C0T29() { // from class: X.0REd
                    @Override // X.C0T29
                    public final void update() {
                        TextRecordLayout textRecordLayout7 = textRecordLayout6;
                        textRecordLayout7.x = true;
                        TextStickerInputLayout textStickerInputLayout5 = textRecordLayout7.B;
                        if (textStickerInputLayout5 != null) {
                            textStickerInputLayout5.LIZJ();
                        }
                    }
                });
            }
        }
        if (this.b == null) {
            TextRecordLayout textRecordLayout7 = this.a;
            if (textRecordLayout7 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(textRecordLayout7, R.id.anp);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.text.TextRecorderScene$initCloseView$1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view9) throws Resources.NotFoundException {
                        ViewEventTracker.onViewClick(view9);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view9);
                        } else {
                            OperateMonitor.onClick(view9, TextRecorderScene$initCloseView$1.class.getName());
                            LIZ(this, view9);
                        }
                    }

                    /* JADX WARN: Type inference failed for: r0v22, types: [T, com.ss.android.ugc.aweme.view.DuxMultiStylePrompt] */
                    public static void LIZ(TextRecorderScene$initCloseView$1 textRecorderScene$initCloseView$1, View view9) throws Resources.NotFoundException {
                        boolean z;
                        C0S0X c0s0x;
                        String simpleName;
                        C744010T0i c744010T0i;
                        String text;
                        TextRecordLayout textRecordLayout8 = textRecorderScene$initCloseView$1.a.a;
                        if (textRecordLayout8 != null && (c744010T0i = textRecordLayout8.f) != null && (text = c744010T0i.getText()) != null && text.length() > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            C0REZ c0rez = textRecorderScene$initCloseView$1.a;
                            AFLambdaS314S0000000_16.get$arr$(752);
                            ALambdaS541S0200000_16 aLambdaS541S0200000_16 = new ALambdaS541S0200000_16(c0rez, view9, 101);
                            ALambdaS847S0100000_16 aLambdaS847S0100000_16 = new ALambdaS847S0100000_16(textRecorderScene$initCloseView$1.a, 937);
                            c0rez.getClass();
                            DuxMultiStylePrompt.Style style = DuxMultiStylePrompt.Style.POP_OVER;
                            Ref.ObjectRef objectRef = new Ref.ObjectRef();
                            if (style == DuxMultiStylePrompt.Style.ALERT_DIALOG) {
                                c0s0x = new C0S0X(c0rez.requireActivity().getResources().getString(R.string.__res_0x7f1175d7), null, 14);
                            } else {
                                c0s0x = null;
                            }
                            String string = c0rez.requireActivity().getResources().getString(R.string.__res_0x7f110d16);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            String string2 = c0rez.requireActivity().getResources().getString(R.string.__res_0x7f110d1a);
                            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                            ?? LIZJ = C716270RwU.LIZJ(SceneExtensionsKt.LJ(c0rez), style, new C0S0W(CollectionsKt__CollectionsKt.listOf((Object[]) new C0S0Y[]{new C0S0Y(string, Integer.valueOf(R.drawable.__res_0x7f082594), true, null, new ALambdaS485S0200000_12(objectRef, (Ref.ObjectRef<DuxMultiStylePrompt>) aLambdaS541S0200000_16, (Function0<Unit>) 329), 8), new C0S0Y(string2, Integer.valueOf(R.drawable.__res_0x7f082598), false, null, new ALambdaS485S0200000_12(objectRef, (Ref.ObjectRef<DuxMultiStylePrompt>) aLambdaS847S0100000_16, (Function0<Unit>) 330), 12)}), c0s0x), c0rez.b, null);
                            objectRef.element = LIZJ;
                            LIZJ.LJFF(0, 0);
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(textRecorderScene$initCloseView$1.toString());
                                    sb.append(',');
                                    if (view9 == null) {
                                        simpleName = null;
                                    } else {
                                        simpleName = view9.getClass().getSimpleName();
                                    }
                                    sb.append(simpleName);
                                    sb.append(',');
                                    sb.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb.toString());
                                    return;
                                }
                                return;
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tex.TextRecorderScene$initCloseView$1", "com_ss_android_ugc_aweme_text_TextRecorderScene$initCloseView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                return;
                            }
                        }
                        textRecorderScene$initCloseView$1.a.getClass();
                        KProperty<Object>[] kPropertyArr = C0REZ.i;
                        throw null;
                    }
                });
            }
            if (this.h.getFirst().booleanValue()) {
                boolean zBooleanValue = this.h.getSecond().booleanValue();
                View view9 = this.b;
                if (view9 instanceof ImageView) {
                    Intrinsics.checkNotNull(view9, "null cannot be cast to non-null type android.widget.ImageView");
                    ImageView imageView2 = (ImageView) view9;
                    if (zBooleanValue) {
                        i2 = R.drawable.__res_0x7f0830ec;
                    } else {
                        i2 = R.drawable.__res_0x7f08266f;
                    }
                    imageView2.setImageResource(i2);
                    View view10 = this.b;
                    Intrinsics.checkNotNull(view10, "null cannot be cast to non-null type android.widget.ImageView");
                    if (zBooleanValue) {
                        i3 = R.string.__res_0x7f1114a8;
                    } else {
                        i3 = R.string.__res_0x7f1108d8;
                    }
                    view10.setContentDescription(getString(i3));
                    this.h = new Pair<>(Boolean.FALSE, Boolean.valueOf(zBooleanValue));
                } else if (view9 == null) {
                    this.h = new Pair<>(Boolean.TRUE, Boolean.valueOf(zBooleanValue));
                }
                this.h = new Pair<>(Boolean.FALSE, Boolean.TRUE);
            }
            View view11 = this.b;
            if (view11 != null) {
                layoutParams = view11.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.leftMargin = C423810Gcq.LIZ(C681920QiB.LIZ(UIUtils.px2dip(requireSceneContext(), C706770RhA.LJIIIZ(requireSceneContext()))));
                throw null;
            }
            throw null;
        }
        throw null;
    }

    @Override // X.InterfaceC1363420lTV
    public final void keyBoardShow(int i2) {
        TextStickerInputLayout textStickerInputLayout;
        TextRecordLayout textRecordLayout = this.a;
        if (textRecordLayout != null && (textStickerInputLayout = textRecordLayout.B) != null) {
            textStickerInputLayout.LJIILL(i2);
        }
        KProperty<Object>[] kPropertyArr = i;
        throw null;
    }

    @Override // X.InterfaceC1363420lTV
    public final void keyBoardHide(int i2) {
        TextStickerInputLayout textStickerInputLayout;
        TextRecordLayout textRecordLayout = this.a;
        if (textRecordLayout != null && (textStickerInputLayout = textRecordLayout.B) != null) {
            textStickerInputLayout.LJIILL(0);
        }
        TextRecordLayout textRecordLayout2 = this.a;
        if (textRecordLayout2 != null) {
            textRecordLayout2.LIZIZ();
        }
        KProperty<Object>[] kPropertyArr = i;
        throw null;
    }

    @Override // X.AbstractC687310Qqs, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2e95, container, false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.wvj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.f = (ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
