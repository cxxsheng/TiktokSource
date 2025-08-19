package X;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene;
import com.bytedance.android.livesdk.chatroom.ui.StrokeTextView;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PvW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C664710PvW {
    public final MicSeatScene LIZ;
    public final ViewGroup LIZIZ;
    public final InterfaceC665060Pw5 LIZJ;
    public final boolean LIZLLL;
    public final Integer LJ;
    public final boolean LJFF;
    public final InterfaceC664060PuT LJI;
    public final FrameLayout LJII;
    public Typeface LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;
    public String LJIIL;
    public boolean LJIILIIL;
    public final StrokeTextView LJIILJJIL;
    public final ImageView LJIILL;
    public final HSImageView LJIILLIIL;
    public final FrameLayout LJIIZILJ;
    public final ImageView LJIJ;
    public boolean LJIJI;

    public final void LIZ() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        Object obj = this.LIZJ;
        if ((obj instanceof ViewGroup) && (viewGroup = (ViewGroup) obj) != null) {
            ViewParent parent = this.LJII.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, this.LJII);
            }
            viewGroup.addView(this.LJII);
            this.LJIJI = true;
        }
    }

    public final String LIZJ() {
        IRoom value;
        String anchorId = this.LJIIJJI;
        if (anchorId == null) {
            InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
            if (room != null && (value = room.getValue()) != null && (anchorId = value.getAnchorId()) != null) {
                this.LJIIJJI = anchorId;
            } else {
                return null;
            }
        }
        return anchorId;
    }

    public static void LJ(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (view.getVisibility() != 0) {
            view.animate().alpha(1.0f).setDuration(600L).start();
            view.setVisibility(0);
        }
    }

    public final void LIZIZ(boolean z) {
        FrameLayout.LayoutParams layoutParams;
        Integer num;
        int iLJIIJ;
        FrameLayout frameLayout = this.LJIIZILJ;
        ViewGroup.LayoutParams layoutParams2 = null;
        if (frameLayout != null) {
            layoutParams2 = frameLayout.getLayoutParams();
        }
        if (!(layoutParams2 instanceof FrameLayout.LayoutParams) || (layoutParams = (FrameLayout.LayoutParams) layoutParams2) == null) {
            return;
        }
        switch (C663740Ptx.LIZ[this.LIZ.ordinal()]) {
            case 1:
            case 2:
                if (!this.LJIJI) {
                    LIZ();
                }
                if (this.LJFF) {
                    layoutParams.topMargin = UtilityKotlinExtentionsKt.LJIIJ(2);
                    layoutParams.leftMargin = UtilityKotlinExtentionsKt.LJIIJ(3);
                    break;
                } else {
                    layoutParams.topMargin = C1621630sBy.LIZJ(6.0f);
                    layoutParams.leftMargin = C1621630sBy.LIZJ(11.0f);
                    break;
                }
            case 3:
                if (!this.LJIJI) {
                    LIZ();
                }
                layoutParams.topMargin = UtilityKotlinExtentionsKt.LJIIJ(8);
                layoutParams.leftMargin = UtilityKotlinExtentionsKt.LJIIJ(22);
                break;
            case 4:
                layoutParams.leftMargin = UtilityKotlinExtentionsKt.LJIIJ(6);
                layoutParams.topMargin = UtilityKotlinExtentionsKt.LJIIJ(22);
                break;
            case 5:
                if (this.LJFF) {
                    layoutParams.leftMargin = UtilityKotlinExtentionsKt.LJIIJ(24);
                    layoutParams.topMargin = UtilityKotlinExtentionsKt.LJIIJ(10);
                    break;
                } else {
                    layoutParams.topMargin = UtilityKotlinExtentionsKt.LJIIJ(6);
                    layoutParams.leftMargin = UtilityKotlinExtentionsKt.LJIIJ(21);
                    break;
                }
            case 6:
                layoutParams.leftMargin = C1621630sBy.LIZJ(12.0f);
                layoutParams.topMargin = UtilityKotlinExtentionsKt.LJIIJ(4);
                break;
            case 7:
                if (!z && !this.LJIILIIL) {
                    layoutParams.leftMargin = UtilityKotlinExtentionsKt.LJIIJ(12);
                    layoutParams.topMargin = (int) UtilityKotlinExtentionsKt.LJIIIZ(20.0f);
                    break;
                } else {
                    layoutParams.leftMargin = UtilityKotlinExtentionsKt.LJIIJ(12);
                    Integer num2 = this.LJ;
                    if ((num2 != null && num2.intValue() == 7) || ((num = this.LJ) != null && num.intValue() == 15)) {
                        layoutParams.topMargin = UtilityKotlinExtentionsKt.LJIIJ(152);
                        break;
                    } else {
                        if (this.LJIILIIL) {
                            iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(22);
                        } else {
                            iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(12);
                        }
                        layoutParams.topMargin = iLJIIJ;
                        break;
                    }
                }
                break;
        }
        FrameLayout frameLayout2 = this.LJIIZILJ;
        if (frameLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, layoutParams);
        }
    }

    public final void LIZLLL(int i, C664810Pvg c664810Pvg) {
        C663160Pt1 c663160Pt1D;
        if (c664810Pvg != null) {
            String strLIZJ = c664810Pvg.LIZJ();
            if (!Intrinsics.areEqual(this.LJIIL, strLIZJ)) {
                LIZIZ(Intrinsics.areEqual(LIZJ(), strLIZJ));
                this.LJIIL = strLIZJ;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleEmojiInfo@@更新");
            sb.append(c664810Pvg.LIZJ());
            ALogger.i("RandomEmojiManager", StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("handleEmojiInfo@@：");
            sb2.append(c664810Pvg.LJI());
            sb2.append("--");
            sb2.append(c664810Pvg.LJIIIIZZ());
            sb2.append("--");
            sb2.append(c664810Pvg.LIZLLL());
            sb2.append("--");
            sb2.append(this.LIZLLL);
            ALogger.i("RandomEmojiManager", StringBuilderCache.release(sb2));
            String strLIZ = null;
            if (c664810Pvg.LIZLLL() == 8) {
                this.LJII.setVisibility(8);
                this.LJIIIZ = null;
                this.LJIIJ = null;
                return;
            }
            this.LJII.setVisibility(0);
            this.LJIIZILJ.setVisibility(0);
            if (Intrinsics.areEqual(this.LJIIIZ, c664810Pvg.LJI()) && Intrinsics.areEqual(c664810Pvg.LJIIIIZZ(), this.LJIIJ) && !Intrinsics.areEqual(this.LJIIIZ, "0")) {
                ALogger.i("RandomEmojiManager", "same resource");
                return;
            }
            this.LJIIIZ = c664810Pvg.LJI();
            this.LJIIJ = c664810Pvg.LJIIIIZZ();
            ImageView imageView = this.LJIILL;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            HSImageView hSImageView = this.LJIILLIIL;
            if (hSImageView != null) {
                hSImageView.setVisibility(8);
            }
            this.LJIJ.setVisibility(8);
            this.LJIILJJIL.setVisibility(8);
            if (Intrinsics.areEqual(c664810Pvg.LJI(), "2")) {
                C664940Pvt c664940PvtLJII = c664810Pvg.LJII();
                if (c664940PvtLJII != null) {
                    strLIZ = c664940PvtLJII.LIZ();
                }
                if (Intrinsics.areEqual(strLIZ, ProfileManager.VERSION) && !TextUtils.isEmpty(c664810Pvg.LJIIIIZZ())) {
                    HSImageView hSImageView2 = this.LJIILLIIL;
                    if (hSImageView2 != null) {
                        hSImageView2.setVisibility(0);
                    }
                    LJ(this.LJIIZILJ);
                    HSImageView hSImageView3 = this.LJIILLIIL;
                    PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(c664810Pvg.LJIIIIZZ());
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
                    hSImageView3.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
                    return;
                }
                C663210Pt6 c663210Pt6 = new C663210Pt6(c664810Pvg);
                InterfaceC665060Pw5 interfaceC665060Pw5 = this.LIZJ;
                if (interfaceC665060Pw5 != null) {
                    interfaceC665060Pw5.LJ(c663210Pt6);
                }
                ALogger.w("RandomEmojiManager", "reset隐藏");
                LJ(this.LJIIZILJ);
                InterfaceC664060PuT interfaceC664060PuT = this.LJI;
                if (interfaceC664060PuT == null || (c663160Pt1D = interfaceC664060PuT.d(i)) == null) {
                    return;
                }
                c663160Pt1D.LJ(c663210Pt6);
                return;
            }
            if (Intrinsics.areEqual(c664810Pvg.LJI(), ProfileManager.VERSION)) {
                LJ(this.LJIIZILJ);
                this.LJIJ.setVisibility(0);
                this.LJIIZILJ.setVisibility(0);
                ImageUtil.LJII(this.LJIJ, c664810Pvg.LJIIIIZZ());
                return;
            }
            if (!Intrinsics.areEqual(c664810Pvg.LJI(), "0")) {
                return;
            }
            this.LJIILJJIL.setText(c664810Pvg.LJIIIIZZ());
            this.LJIILJJIL.setVisibility(0);
            C664940Pvt c664940PvtLJII2 = c664810Pvg.LJII();
            if (c664940PvtLJII2 != null) {
                this.LJIILJJIL.setTextSize(1, c664940PvtLJII2.LIZJ());
                String strLJ = c664940PvtLJII2.LJ();
                if (strLJ != null) {
                    this.LJIILJJIL.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLJ));
                }
                String strLIZLLL = c664940PvtLJII2.LIZLLL();
                if (strLIZLLL != null) {
                    this.LJIILJJIL.LJIJJ(UtilityKotlinExtentionsKt.LJIIIZ(2), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLIZLLL));
                } else {
                    this.LJIILJJIL.LJIJJ(0.0f, -1);
                }
                String strLIZIZ = c664940PvtLJII2.LIZIZ();
                if (strLIZIZ != null && (!TextUtils.isEmpty(strLIZIZ))) {
                    ImageView imageView2 = this.LJIILL;
                    if (imageView2 != null) {
                        imageView2.setVisibility(0);
                    }
                    ImageUtil.LJII(this.LJIILL, strLIZIZ);
                }
                StrokeTextView strokeTextView = this.LJIILJJIL;
                if (this.LJIIIIZZ == null) {
                    try {
                        Typeface typefaceCreateFromAsset = Typeface.createFromAsset(this.LIZIZ.getContext().getAssets(), "fonts/SFCompactDisplay-Bold_Num.ttf");
                        this.LJIIIIZZ = typefaceCreateFromAsset;
                        strokeTextView.setTypeface(typefaceCreateFromAsset);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.rev1.com.vie54.ran7", "intyfac", "java/lang/Exception", ProfileManager.VERSION);
                        ALogger.e("RandomEmojiManager", "initTypeFace error");
                    }
                }
            }
            LJ(this.LJIIZILJ);
        }
    }

    public C664710PvW(MicSeatScene scene, ViewGroup root, InterfaceC665060Pw5 interfaceC665060Pw5, boolean z, boolean z2, InterfaceC664060PuT interfaceC664060PuT, int i) {
        int i2;
        ViewGroup viewGroup;
        boolean z3 = z2;
        Integer numLJI = (i & 16) != 0 ? C309430Bxq.LJI() : null;
        z3 = (i & 32) != 0 ? false : z3;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(root, "root");
        this.LIZ = scene;
        this.LIZIZ = root;
        this.LIZJ = interfaceC665060Pw5;
        this.LIZLLL = z;
        this.LJ = numLJI;
        this.LJFF = z3;
        this.LJI = interfaceC664060PuT;
        int iLIZJ = C1621630sBy.LIZJ(21.0f);
        FrameLayout frameLayout = new FrameLayout(root.getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, -1));
        this.LJII = frameLayout;
        Context context = root.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        StrokeTextView strokeTextView = new StrokeTextView(context);
        strokeTextView.setTextColor(-1);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(strokeTextView, layoutParams);
        strokeTextView.setMinWidth(iLIZJ);
        strokeTextView.setMinHeight(iLIZJ);
        strokeTextView.setGravity(17);
        strokeTextView.setLines(1);
        this.LJIILJJIL = strokeTextView;
        ImageView imageView = new ImageView(root.getContext());
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(iLIZJ, iLIZJ);
        layoutParams2.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams2);
        this.LJIILL = imageView;
        HSImageView hSImageView = new HSImageView(root.getContext());
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(iLIZJ, iLIZJ);
        layoutParams3.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView, layoutParams3);
        hSImageView.setVisibility(8);
        this.LJIILLIIL = hSImageView;
        FrameLayout frameLayout2 = new FrameLayout(root.getContext());
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams4.topMargin = C1621630sBy.LIZJ(13.0f);
        layoutParams4.leftMargin = C1621630sBy.LIZJ(13.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, layoutParams4);
        frameLayout2.addView(imageView);
        frameLayout2.addView(strokeTextView);
        frameLayout2.addView(hSImageView);
        frameLayout.addView(frameLayout2);
        this.LJIIZILJ = frameLayout2;
        ImageView imageView2 = new ImageView(root.getContext());
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(iLIZJ, iLIZJ);
        layoutParams5.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView2, layoutParams5);
        frameLayout2.addView(imageView2);
        this.LJIJ = imageView2;
        frameLayout.setId(R.id._1cp_res_0x7f0ab22d);
        SceneContextHookUtil.setViewInvokePoint(frameLayout, "com.bytedance.android.live.liveinteract.revenue.common.vieweffect.RandomEmojiManager.<init>()");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id._1cp_res_0x7f0ab22d);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ViewParent parent = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            }
        }
        ViewGroup.LayoutParams layoutParams6 = frameLayout2.getLayoutParams();
        if ((layoutParams6 instanceof FrameLayout.LayoutParams) && layoutParams6 != null && ((i2 = C663740Ptx.LIZ[scene.ordinal()]) == 1 || i2 == 2)) {
            ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.vco);
            if (viewGroup2 != null) {
                viewGroup2.addView(frameLayout);
                this.LJIJI = true;
            } else {
                LIZ();
            }
        }
        LIZIZ(z);
        if (!this.LJIJI) {
            root.addView(frameLayout);
        }
    }
}
