package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.StateHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0McC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C576290McC {
    public final C576320McF LIZ;
    public final InterfaceC576170Mc0 LIZIZ;
    public Context LIZJ;
    public ViewGroup LIZLLL;
    public View LJ;
    public View LJFF;
    public C576300McD LJI;
    public AbstractC576280McB LJII;
    public boolean LJIIIIZZ;

    public final boolean LIZIZ() {
        AbstractC576280McB abstractC576280McB = this.LJII;
        if (abstractC576280McB != null) {
            return abstractC576280McB.LJI();
        }
        return true;
    }

    public final void LIZJ() {
        AbstractC576280McB abstractC576280McB = this.LJII;
        if (abstractC576280McB != null) {
            abstractC576280McB.LJIILL();
            C576300McD c576300McD = this.LJI;
            if (c576300McD != null) {
                C576540Mcb c576540Mcb = c576300McD.LIZ;
                c576540Mcb.getClass();
                int i = abstractC576280McB.a;
                C576490McW c576490McW = c576540Mcb.LIZ.get(i);
                if (c576490McW == null) {
                    c576490McW = new C576490McW();
                    c576540Mcb.LIZ.put(i, c576490McW);
                }
                ArrayList arrayList = (ArrayList) c576490McW.LIZ;
                if (c576490McW.LIZIZ > arrayList.size()) {
                    arrayList.add(abstractC576280McB);
                }
            }
        }
        this.LJII = null;
    }

    public final void LJFF(AbstractC576280McB abstractC576280McB) {
        ViewGroup viewGroup;
        View view = abstractC576280McB.d;
        ViewParent parent = null;
        if (view != null) {
            parent = view.getParent();
        }
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
        }
        ViewGroup viewGroup2 = this.LIZLLL;
        if (viewGroup2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup2);
        }
        ViewGroup viewGroup3 = this.LIZLLL;
        if (viewGroup3 != null) {
            viewGroup3.addView(view);
        }
    }

    public C576290McC(C576320McF refSireGroup, InterfaceC576170Mc0 sireContext) {
        Intrinsics.checkNotNullParameter(refSireGroup, "refSireGroup");
        Intrinsics.checkNotNullParameter(sireContext, "sireContext");
        this.LIZ = refSireGroup;
        this.LIZIZ = sireContext;
    }

    public final void LIZLLL(AbstractC576280McB abstractC576280McB, boolean z) {
        int i;
        if (!abstractC576280McB.LIZJ()) {
            View view = this.LJ;
            if (view != null) {
                view.setVisibility(8);
            }
            View view2 = this.LJFF;
            if (view2 != null) {
                view2.setVisibility(8);
                return;
            }
            return;
        }
        InterfaceC576170Mc0 sireContext = this.LIZIZ;
        Intrinsics.checkNotNullParameter(sireContext, "sireContext");
        if (sireContext.isWallpaperFinalSet()) {
            i = R.drawable.im_bg_ref_msg_line_has_wallpaper;
        } else if (C1865790yXm.LJIILJJIL()) {
            i = R.drawable.im_bg_ref_msg_line_night;
        } else {
            i = R.drawable.im_bg_ref_msg_line_opt;
        }
        if (z) {
            View view3 = this.LJFF;
            if (view3 != null) {
                view3.setBackgroundResource(i);
            }
            View view4 = this.LJ;
            if (view4 != null) {
                view4.setVisibility(8);
            }
            View view5 = this.LJFF;
            if (view5 != null) {
                view5.setVisibility(0);
                return;
            }
            return;
        }
        View view6 = this.LJ;
        if (view6 != null) {
            view6.setBackgroundResource(i);
        }
        View view7 = this.LJ;
        if (view7 != null) {
            view7.setVisibility(0);
        }
        View view8 = this.LJFF;
        if (view8 == null) {
            return;
        }
        view8.setVisibility(8);
    }

    public final void LJ(AbstractC576280McB abstractC576280McB, boolean z) {
        int paddingLeft;
        ViewGroup.LayoutParams params;
        C576320McF c576320McF = this.LIZ;
        View parentView = c576320McF.getParentView();
        int paddingRight = 0;
        if (parentView != null) {
            paddingLeft = parentView.getPaddingLeft();
        } else {
            paddingLeft = 0;
        }
        int iLJIIJJI = abstractC576280McB.LJIIJJI();
        View parentView2 = this.LIZ.getParentView();
        if (parentView2 != null) {
            paddingRight = parentView2.getPaddingRight();
        }
        int iLJIIJ = abstractC576280McB.LJIIJ();
        View parentView3 = c576320McF.getParentView();
        if (parentView3 != null) {
            parentView3.setPadding(paddingLeft, iLJIIJJI, paddingRight, iLJIIJ);
        }
        View parentView4 = this.LIZ.getParentView();
        if (parentView4 != null) {
            params = parentView4.getLayoutParams();
        } else {
            params = null;
        }
        if (params instanceof LinearLayout.LayoutParams) {
            ((LinearLayout.LayoutParams) params).gravity = abstractC576280McB.LJIILJJIL(z);
            C576320McF c576320McF2 = this.LIZ;
            c576320McF2.getClass();
            Intrinsics.checkNotNullParameter(params, "params");
            View parentView5 = c576320McF2.getParentView();
            if (parentView5 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(parentView5, params);
            }
        }
    }

    public final void LIZ(Message message, C1702080uHj c1702080uHj) {
        C572130MPg c572130MPg;
        Context context;
        if (message != null) {
            StateHelper.LIZ.getClass();
            if (StateHelper.LIZIZ(message)) {
                try {
                    this.LIZ.setVisibility(0);
                    this.LJIIIIZZ = true;
                    if (this.LIZLLL == null) {
                        this.LIZLLL = (ViewGroup) this.LIZ.LIZJ(R.id.vty);
                    }
                    if (this.LJ == null) {
                        this.LJ = (View) this.LIZ.LIZJ(R.id.vtz);
                    }
                    if (this.LJFF == null) {
                        this.LJFF = (View) this.LIZ.LIZJ(R.id.vt1);
                    }
                    if (this.LIZJ == null) {
                        View parentView = this.LIZ.getParentView();
                        if (parentView != null) {
                            context = parentView.getContext();
                        } else {
                            context = null;
                        }
                        Intrinsics.checkNotNull(context);
                        this.LIZJ = context;
                    }
                    Context context2 = this.LIZJ;
                    if (context2 != null) {
                        c572130MPg = (C572130MPg) InjectionViewModelKt.LIZIZ(context2, "text_once_view_manager");
                    } else {
                        c572130MPg = null;
                    }
                    RefMsgHint refMsgHintLJIJI = StateHelper.LJIJI(message, c572130MPg);
                    if (refMsgHintLJIJI != null) {
                        if (this.LJI == null) {
                            Context context3 = this.LIZJ;
                            Intrinsics.checkNotNull(context3);
                            this.LJI = new C576300McD(context3);
                        }
                        C576300McD c576300McD = this.LJI;
                        if (c576300McD != null) {
                            ViewGroup viewGroup = this.LIZLLL;
                            Intrinsics.checkNotNull(viewGroup);
                            AbstractC576280McB abstractC576280McBLIZ = c576300McD.LIZ(refMsgHintLJIJI, viewGroup, this.LJII);
                            this.LJII = abstractC576280McBLIZ;
                            boolean zIsMsgSender = this.LIZIZ.isMsgSender();
                            ViewGroup parentView2 = this.LIZLLL;
                            Intrinsics.checkNotNull(parentView2);
                            Intrinsics.checkNotNullParameter(parentView2, "parentView");
                            abstractC576280McBLIZ.c = parentView2;
                            InterfaceC576170Mc0 sireContext = this.LIZIZ;
                            Intrinsics.checkNotNullParameter(sireContext, "sireContext");
                            abstractC576280McBLIZ.e = sireContext;
                            abstractC576280McBLIZ.LIZ(refMsgHintLJIJI, c1702080uHj);
                            LJFF(abstractC576280McBLIZ);
                            LIZLLL(abstractC576280McBLIZ, zIsMsgSender);
                            LJ(abstractC576280McBLIZ, zIsMsgSender);
                            C576160Mbz.LJ(this.LIZIZ, abstractC576280McBLIZ.LJIJI(zIsMsgSender));
                            if (!abstractC576280McBLIZ.LIZLLL()) {
                                this.LIZIZ.bindExtraMentionTips(null, 11.0f);
                                return;
                            } else {
                                this.LIZIZ.bindExtraMentionTips(abstractC576280McBLIZ.LJ(message), 11.0f);
                                return;
                            }
                        }
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("msgRefHint is null when parse msg->");
                    sb.append(message);
                    throw new Exception(StringBuilderCache.release(sb));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.ref4.sir.co.sir1", "bi", "java/lang/Exception", ProfileManager.VERSION);
                    this.LIZIZ.bindExtraMentionTips(null, 11.0f);
                    this.LIZ.setVisibility(8);
                    this.LJIIIIZZ = false;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("SireCellHolder: hide sire e->");
                    sb2.append(e.getMessage());
                    IMLog.LIZJ(StringBuilderCache.release(sb2));
                    String message2 = e.getMessage();
                    if (message2 == null) {
                        message2 = "";
                    }
                    C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                    c1849320y7D.LJJIFFI("cause", message2);
                    C1866710yZG.LJFF("sire_illegal_hide_event", c1849320y7D.builder());
                    return;
                }
            }
        }
        this.LIZIZ.bindExtraMentionTips(null, 11.0f);
        this.LIZ.setVisibility(8);
        this.LJIIIIZZ = false;
    }
}
