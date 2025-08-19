package X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.following.ui.moreOption.option.CancelFollowOption;
import com.ss.android.ugc.aweme.following.ui.moreOption.option.ItemType;
import com.ss.android.ugc.aweme.following.ui.moreOption.option.SpecialFollowOption;
import com.ss.android.ugc.aweme.following.ui.moreOption.option.TopSwitchOption;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.IFollowRelationService;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10xK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19455510xK {
    public static final /* synthetic */ int LIZ = 0;

    public static List LIZ(List list, final C19455710xM param) {
        View.OnClickListener c19455410xJ;
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(param, "param");
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String name = ((Class) it.next()).getName();
            if (name.equals(C19455210xH.class.getName()) && !RelationService.INSTANCE.remarkNameService().LIZJ()) {
                c19455410xJ = new C19455210xH(param);
            } else if (name.equals(C19456110xQ.class.getName())) {
                c19455410xJ = new C19455210xH(param) { // from class: X.10xQ
                    public final int f;
                    public final int g;

                    @Override // X.C19455210xH, X.AbstractViewOnClickListenerC19455010xF
                    public final int LIZIZ() {
                        return this.f;
                    }

                    @Override // X.C19455210xH, X.AbstractViewOnClickListenerC19455010xF
                    public final int LIZJ() {
                        return this.g;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(param);
                        Intrinsics.checkNotNullParameter(param, "param");
                        this.f = R.drawable.__res_0x7f085009;
                        this.g = R.color.TextReverse;
                    }
                };
            } else if (name.equals(C19455410xJ.class.getName())) {
                c19455410xJ = new C19455410xJ(param);
            } else if (name.equals(C19456210xR.class.getName())) {
                c19455410xJ = new C19455410xJ(param) { // from class: X.10xR
                    public final int f;
                    public final int g;

                    @Override // X.C19455410xJ, X.AbstractViewOnClickListenerC19455010xF
                    public final int LIZIZ() {
                        return this.f;
                    }

                    @Override // X.C19455410xJ, X.AbstractViewOnClickListenerC19455010xF
                    public final int LIZJ() {
                        return this.g;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(param);
                        Intrinsics.checkNotNullParameter(param, "param");
                        this.f = R.drawable.__res_0x7f08507c;
                        this.g = R.color.TextReverse;
                    }
                };
            } else if (name.equals(C19455810xN.class.getName())) {
                c19455410xJ = new C19455810xN(param);
            } else if (name.equals(TopSwitchOption.class.getName())) {
                c19455410xJ = new TopSwitchOption(param);
            } else if (name.equals(CancelFollowOption.class.getName())) {
                c19455410xJ = new CancelFollowOption(param);
            } else if (name.equals(C19455310xI.class.getName())) {
                c19455410xJ = new AbstractViewOnClickListenerC19455010xF(param) { // from class: X.10xI
                    public final int b;
                    public final int c;
                    public final int d;
                    public final String e;

                    @Override // X.AbstractViewOnClickListenerC19455010xF
                    public final int LIZIZ() {
                        return this.c;
                    }

                    @Override // X.AbstractViewOnClickListenerC19455010xF
                    public final int LIZJ() {
                        return this.d;
                    }

                    @Override // X.AbstractViewOnClickListenerC19455010xF
                    public final int LIZLLL() {
                        return this.b;
                    }

                    @Override // X.AbstractViewOnClickListenerC19455010xF
                    public final String getTag() {
                        return this.e;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(param);
                        Intrinsics.checkNotNullParameter(param, "param");
                        this.b = R.string.__res_0x7f116f12;
                        this.c = R.drawable.__res_0x7f085024;
                        this.d = R.color.TextPrimary;
                        this.e = ItemType.CANCEL_TOP.getItem();
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LJ(this, view);
                        } else {
                            OperateMonitor.onClick(view, C19455310xI.class.getName());
                            LJ(this, view);
                        }
                    }

                    public static void LJ(C19455310xI c19455310xI, View view) {
                        String simpleName;
                        c19455310xI.getClass();
                        String uid = c19455310xI.a.LIZLLL.getUid();
                        String str = "";
                        if (uid == null) {
                            uid = "";
                        }
                        String secUid = c19455310xI.a.LIZLLL.getSecUid();
                        if (secUid != null) {
                            str = secUid;
                        }
                        C19455710xM c19455710xM = c19455310xI.a;
                        C194766111t.LIZIZ(uid, str, 0, c19455710xM.LIZ, c19455710xM.LIZJ, null, 0, null, 480);
                        c19455310xI.a.LJ.invoke();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(c19455310xI.toString());
                                sb.append(',');
                                if (view == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fol.ui.mor4.opt1.CancelTopOption", "com_ss_android_ugc_aweme_following_ui_moreOption_option_CancelTopOption_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                };
            } else if (name.equals(C19455610xL.class.getName())) {
                c19455410xJ = new AbstractViewOnClickListenerC19455010xF(param) { // from class: X.10xL
                    @Override // X.AbstractViewOnClickListenerC19455010xF
                    public final int LIZIZ() {
                        return R.drawable.__res_0x7f082021;
                    }

                    @Override // X.AbstractViewOnClickListenerC19455010xF
                    public final int LIZJ() {
                        return R.color.TextReverse;
                    }

                    @Override // X.AbstractViewOnClickListenerC19455010xF
                    public final int LIZLLL() {
                        return R.string.__res_0x7f113268;
                    }

                    @Override // X.AbstractViewOnClickListenerC19455010xF
                    public final String getTag() {
                        return ItemType.SET_UPDATE_REMINDER.getItem();
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(param);
                        Intrinsics.checkNotNullParameter(param, "param");
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LJ(this, view);
                        } else {
                            OperateMonitor.onClick(view, C19455610xL.class.getName());
                            LJ(this, view);
                        }
                    }

                    public static void LJ(C19455610xL c19455610xL, View view) {
                        String simpleName;
                        Context context = c19455610xL.a.LIZ;
                        if (context instanceof FragmentActivity) {
                            IFollowRelationService iFollowRelationService = C985103mQ.LIZ;
                            FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
                            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                            C19455710xM c19455710xM = c19455610xL.a;
                            iFollowRelationService.LJIIJJI(supportFragmentManager, c19455710xM.LIZLLL, "following", "following_more", c19455710xM.LJI);
                            c19455610xL.a.LJ.invoke();
                        }
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(c19455610xL.toString());
                                sb.append(',');
                                if (view == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fol.ui.mor4.opt1.SetUpdateReminderOption", "com_ss_android_ugc_aweme_following_ui_moreOption_option_SetUpdateReminderOption_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                };
            } else if (name.equals(SpecialFollowOption.class.getName())) {
                c19455410xJ = new SpecialFollowOption(param);
            }
            arrayList.add(c19455410xJ);
        }
        return arrayList;
    }
}
