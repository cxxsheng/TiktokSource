package X;

import Y.ACListenerS80S0100000_43;
import Y.AConsumerS130S0100000_43;
import Y.AConsumerS182S0000000_19;
import Y.AObjectS134S0000000_43;
import Y.AObjectS23S0210000_32;
import Y.AObjectS2S0010000_43;
import Y.AObjectS332S0100000_43;
import Y.ARunnableS174S0200000_43;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Switch;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.impl.constants.RandomMatchCheckSource;
import com.bytedance.android.live.revlink.impl.pk.dialog.fragment.InteractPKTimeDialogFragment;
import com.bytedance.android.live.revlink.impl.pk.randompkcheck.RandomPKAttentionFragment;
import com.bytedance.android.live.revlink.impl.pk.ui.RevScrollListenerView;
import com.bytedance.android.live.uikit.rtl.AutoRTLImageView;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.link.model.IAnchorLinkSettings;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomSpecificSceneTypeInfo;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.tools.kcp.spongepreference.runtime.Preference;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* renamed from: X.176D, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C176D extends C176B implements View.OnClickListener, CompoundButton.OnCheckedChangeListener, C178U {
    public static final /* synthetic */ int S = 0;
    public ViewGroup A;
    public ViewGroup B;
    public ViewGroup C;
    public Switch D;
    public Switch E;
    public Switch F;
    public Switch G;
    public Switch H;
    public Switch I;

    /* renamed from: J, reason: collision with root package name */
    public Switch f4363J;
    public Switch K;
    public Switch L;
    public boolean M;
    public TextView N;

    /* renamed from: O, reason: collision with root package name */
    public TextView f4364O;
    public boolean P;
    public boolean Q;
    public boolean R = true;
    public TextView f;
    public ImageView g;
    public TextView h;
    public TextView j;
    public ImageView k;
    public TextView l;

    /* renamed from: m, reason: collision with root package name */
    public ImageView f4365m;
    public ImageView n;
    public ViewGroup o;
    public ViewGroup p;
    public Switch q;
    public Switch r;
    public Switch s;

    /* renamed from: t, reason: collision with root package name */
    public Switch f4366t;
    public Switch u;
    public Switch v;
    public Switch w;
    public boolean x;
    public Switch y;
    public TextView z;

    @Override // X.AnonymousClass1754, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/revlink/impl/pk/dialog/fragment/AnchorInteractSettingFragment";
    }

    @Override // X.AnonymousClass1754, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "AnchorInteractSettingFragment";
    }

    @Override // X.AnonymousClass1754
    public final String getTitle() {
        String string = getString(R.string.__res_0x7f118ecc);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // X.C178U
    public final void Tx() {
        TextView textView = this.h;
        Intrinsics.checkNotNull(textView);
        textView.setText(HV(AnonymousClass1768.LIZIZ()));
        TextView textView2 = this.l;
        Intrinsics.checkNotNull(textView2);
        textView2.setText(HV(AnonymousClass1768.LIZ()));
    }

    public final boolean isMobileHorizontal() {
        IRoom room;
        IRoomSpecificSceneTypeInfo sceneTypeInfo;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM == null || (room = interfaceC1642330sjM.getRoom()) == null || (sceneTypeInfo = room.getSceneTypeInfo()) == null || sceneTypeInfo.isLandscapeVerticalRoom() != 1) {
            return false;
        }
        return true;
    }

    @Override // X.AnonymousClass1754
    public final float wV() {
        AnonymousClass1793 anonymousClass1793LJIIIIZZ = AnonymousClass1701.LIZ.LJIIIIZZ();
        if (anonymousClass1793LJIIIIZZ != null && anonymousClass1793LJIIIIZZ.getEnable()) {
            return C1752906my.LIZLLL(C1621630sBy.LJI(), C1752906my.LIZIZ(C1621630sBy.LJI()) * C176F.LIZ(anonymousClass1793LJIIIIZZ)) - 48;
        }
        return 432.0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Map<String, String> IV() {
        IRoom room;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null) {
            room = interfaceC1642330sjM.getRoom();
        } else {
            room = null;
        }
        HashMap map = new HashMap();
        if (room != null) {
            String anchorId = room.getAnchorId();
            anchorId.toString();
            map.put("anchor_id", anchorId);
            map.put("room_id", String.valueOf(room.getId()));
        }
        if (((Boolean) AnonymousClass1768.LJJIII.getValue(null, AnonymousClass1768.LIZ[26])).booleanValue()) {
            map.put("best_invite_anchor_recom_status", "on");
            return map;
        }
        map.put("best_invite_anchor_recom_status", "off");
        return map;
    }

    @Override // X.AnonymousClass1754
    public final View xV() {
        if (!this.R) {
            return null;
        }
        AutoRTLImageView autoRTLImageView = new AutoRTLImageView(getContext(), null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(autoRTLImageView, new RelativeLayout.LayoutParams(C1621630sBy.LIZJ(32.0f), C1621630sBy.LIZJ(32.0f)));
        autoRTLImageView.setImageDrawable(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086acd));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(autoRTLImageView, new ACListenerS80S0100000_43(this, 78));
        LiveAccessibilityHelper.LIZIZ(autoRTLImageView, C1621630sBy.LJJIII(R.string.__res_0x7f119f3c), true);
        return autoRTLImageView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void KV() {
        Preference preference = AnonymousClass1768.LJII;
        KProperty<?>[] kPropertyArr = AnonymousClass1768.LIZ;
        if (!((Boolean) preference.getValue(null, kPropertyArr[6])).booleanValue()) {
            Switch r0 = this.D;
            Intrinsics.checkNotNull(r0);
            r0.setChecked(false);
            JV(8);
        } else {
            Switch r1 = this.D;
            Intrinsics.checkNotNull(r1);
            r1.setChecked(true);
            JV(0);
        }
        if (!this.M) {
            ViewGroup viewGroup = this.C;
            Intrinsics.checkNotNull(viewGroup);
            viewGroup.setVisibility(8);
        }
        Switch r2 = this.E;
        Intrinsics.checkNotNull(r2);
        r2.setChecked(((Boolean) AnonymousClass1768.LJIIIIZZ.getValue(null, kPropertyArr[7])).booleanValue());
        Switch r22 = this.F;
        Intrinsics.checkNotNull(r22);
        r22.setChecked(((Boolean) AnonymousClass1768.LJIIIZ.getValue(null, kPropertyArr[8])).booleanValue());
        Switch r23 = this.G;
        Intrinsics.checkNotNull(r23);
        r23.setChecked(((Boolean) AnonymousClass1768.LJIIJ.getValue(null, kPropertyArr[9])).booleanValue());
        Switch r12 = this.H;
        Intrinsics.checkNotNull(r12);
        r12.setChecked(AnonymousClass1768.LIZLLL());
        Switch r24 = this.I;
        Intrinsics.checkNotNull(r24);
        r24.setChecked(((Boolean) AnonymousClass1768.LJIIL.getValue(null, kPropertyArr[11])).booleanValue());
        Switch r25 = this.f4363J;
        Intrinsics.checkNotNull(r25);
        r25.setChecked(((Boolean) AnonymousClass1768.LJIILIIL.getValue(null, kPropertyArr[12])).booleanValue());
        Switch r26 = this.K;
        Intrinsics.checkNotNull(r26);
        r26.setChecked(((Boolean) AnonymousClass1768.LJIILJJIL.getValue(null, kPropertyArr[13])).booleanValue());
        Switch r27 = this.L;
        Intrinsics.checkNotNull(r27);
        r27.setChecked(((Boolean) AnonymousClass1768.LJIILL.getValue(null, kPropertyArr[14])).booleanValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void MV() {
        Preference preference = AnonymousClass1768.LJIILLIIL;
        KProperty<?>[] kPropertyArr = AnonymousClass1768.LIZ;
        if (!((Boolean) preference.getValue(null, kPropertyArr[15])).booleanValue()) {
            Switch r1 = this.r;
            Intrinsics.checkNotNull(r1);
            r1.setChecked(false);
            ViewGroup viewGroup = this.o;
            Intrinsics.checkNotNull(viewGroup);
            viewGroup.setVisibility(8);
        } else {
            Switch r12 = this.r;
            Intrinsics.checkNotNull(r12);
            r12.setChecked(true);
        }
        if (!this.x) {
            ViewGroup viewGroup2 = this.p;
            Intrinsics.checkNotNull(viewGroup2);
            viewGroup2.setVisibility(8);
        }
        Switch r2 = this.s;
        Intrinsics.checkNotNull(r2);
        r2.setChecked(((Boolean) AnonymousClass1768.LJLLLL.getValue(null, kPropertyArr[92])).booleanValue());
        Switch r22 = this.f4366t;
        Intrinsics.checkNotNull(r22);
        r22.setChecked(((Boolean) AnonymousClass1768.LJIJJ.getValue(null, kPropertyArr[19])).booleanValue());
        Switch r23 = this.u;
        Intrinsics.checkNotNull(r23);
        r23.setChecked(((Boolean) AnonymousClass1768.LJIJJLI.getValue(null, kPropertyArr[20])).booleanValue());
        Switch r24 = this.v;
        Intrinsics.checkNotNull(r24);
        r24.setChecked(((Boolean) AnonymousClass1768.LJIL.getValue(null, kPropertyArr[21])).booleanValue());
        Switch r25 = this.w;
        Intrinsics.checkNotNull(r25);
        r25.setChecked(((Boolean) AnonymousClass1768.LJJ.getValue(null, kPropertyArr[22])).booleanValue());
        Switch r13 = this.q;
        Intrinsics.checkNotNull(r13);
        r13.setChecked(AnonymousClass1768.LJIILL());
        Switch r26 = this.y;
        if (r26 != null) {
            r26.setChecked(((Boolean) AnonymousClass1768.LJIJI.getValue(null, kPropertyArr[18])).booleanValue());
        }
        String str = (String) AnonymousClass1768.LJJII.getValue(null, kPropertyArr[25]);
        Intrinsics.checkNotNull(str);
        if (!TextUtils.isEmpty(str)) {
            TextView textView = this.j;
            Intrinsics.checkNotNull(textView);
            textView.setText(str);
        }
        TextView textView2 = this.h;
        Intrinsics.checkNotNull(textView2);
        textView2.setText(HV(AnonymousClass1768.LIZIZ()));
        TextView textView3 = this.l;
        Intrinsics.checkNotNull(textView3);
        textView3.setText(HV(AnonymousClass1768.LIZ()));
    }

    public final String HV(long j) {
        if (j > 99) {
            return "99+";
        }
        return String.valueOf(j);
    }

    @Override // X.C176B
    public final void FV(int i) {
        if (!this.mStatusViewValid) {
            return;
        }
        TextView textView = this.f;
        Intrinsics.checkNotNull(textView);
        textView.setText(convertTime(i));
    }

    public final void JV(int i) {
        ViewGroup viewGroup = this.A;
        Intrinsics.checkNotNull(viewGroup);
        viewGroup.setVisibility(i);
        ViewGroup viewGroup2 = this.B;
        Intrinsics.checkNotNull(viewGroup2);
        viewGroup2.setVisibility(8);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            GV(this, view);
        } else {
            OperateMonitor.onClick(view, C176D.class.getName());
            GV(this, view);
        }
    }

    public final String convertTime(int i) {
        if (i < 60) {
            String strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f119c21, Integer.valueOf(i));
            Intrinsics.checkNotNullExpressionValue(strLJJIIJ, "getString(...)");
            return strLJJIIJ;
        }
        String strLJJIIJ2 = C1621630sBy.LJJIIJ(R.string.__res_0x7f119c20, Integer.valueOf(i / 60));
        Intrinsics.checkNotNullExpressionValue(strLJJIIJ2, "getString(...)");
        return strLJJIIJ2;
    }

    @Override // X.C176B
    public final void EV(int i, int i2) {
        ((C176A) this.e).LJI(i, i2);
    }

    public static void GV(C176D c176d, View view) {
        c176d.getClass();
        Intrinsics.checkNotNullParameter(view, "view");
        if (view.getId() == R.id.yep || view.getId() == R.id.nps) {
            C1635430sYE c1635430sYE = InteractPKTimeDialogFragment.Companion;
            int iLJFF = ((C176A) c176d.e).LJFF();
            c1635430sYE.getClass();
            InteractPKTimeDialogFragment interactPKTimeDialogFragment = new InteractPKTimeDialogFragment();
            interactPKTimeDialogFragment.mSettingFragment = c176d;
            interactPKTimeDialogFragment.mTimeIndex = iLJFF;
            interactPKTimeDialogFragment.isFromAnchorInteractSetting = true;
            FragmentActivity fragmentActivity = (FragmentActivity) c176d.getContext();
            Intrinsics.checkNotNull(fragmentActivity);
            FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            interactPKTimeDialogFragment.show(supportFragmentManager, "InteractPKTimeDialogFragment");
        }
        if (view.getId() == R.id._1rd_res_0x7f0ab47e || view.getId() == R.id.mmx) {
            InterfaceC210136174x mDialog = c176d.c;
            Intrinsics.checkNotNullExpressionValue(mDialog, "mDialog");
            C210218178b c210218178b = new C210218178b();
            c210218178b.e = new C210239178w(c210218178b, 2);
            c210218178b.c = mDialog;
            c210218178b.g = 2;
            c210218178b.n = c176d;
            mDialog.goToFragment(c210218178b);
            Map<String, String> mapIV = c176d.IV();
            HashMap map = (HashMap) mapIV;
            map.put("reject_type", ProfileManager.VERSION);
            map.put("number", String.valueOf(AnonymousClass1768.LIZIZ()));
            C1148580fsz c1148580fsz = new C1148580fsz();
            new C1148680ft9(c1148580fsz.LIZ).LIZIZ(mapIV);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF != null) {
                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_reject_pk_anchor_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
            }
        }
        if (view.getId() == R.id._1rc_res_0x7f0ab47d || view.getId() == R.id.mmw) {
            InterfaceC210136174x mDialog2 = c176d.c;
            Intrinsics.checkNotNullExpressionValue(mDialog2, "mDialog");
            C210218178b c210218178b2 = new C210218178b();
            c210218178b2.e = new C210239178w(c210218178b2, 1);
            c210218178b2.c = mDialog2;
            c210218178b2.g = 1;
            c210218178b2.n = c176d;
            mDialog2.goToFragment(c210218178b2);
            Map<String, String> mapIV2 = c176d.IV();
            HashMap map2 = (HashMap) mapIV2;
            map2.put("reject_type", "2");
            map2.put("number", String.valueOf(AnonymousClass1768.LIZ()));
            C1148580fsz c1148580fsz2 = new C1148580fsz();
            new C1148680ft9(c1148580fsz2.LIZ).LIZIZ(mapIV2);
            RevenueGlobalScope.Companion companion2 = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF2 = ScopeManager.LJFF(companion2, InterfaceC20867216eR.class);
            if (objLJFF2 != null) {
                ((InterfaceC20867216eR) objLJFF2).LLIZLLLIL("livesdk_reject_pk_anchor_click", c1148580fsz2.LIZIZ, c1148580fsz2.LIZ);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
            }
        }
        if (view.getId() == R.id.tfx) {
            Context context = c176d.getContext();
            Intrinsics.checkNotNull(context);
            C20887816hl c20887816hl = C20887816hl.LIZ;
            c20887816hl.getClass();
            C1486690ogK.LIZIZ(context, (String) C20887816hl.LIZLLL.getValue(c20887816hl, C20887816hl.LIZIZ[1]));
            HashMap map3 = new HashMap();
            map3.put("action_from", "setting");
            C1148580fsz c1148580fsz3 = new C1148580fsz();
            new C1148680ft9(c1148580fsz3.LIZ).LIZIZ(map3);
            C20936016pX c20936016pX = new C20936016pX();
            c20936016pX.LIZIZ(LogCommon.ROOM);
            ((ArrayList) c1148580fsz3.LIZIZ).addAll(c20936016pX.LIZ);
            RevenueGlobalScope.Companion companion3 = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF3 = ScopeManager.LJFF(companion3, InterfaceC20867216eR.class);
            if (objLJFF3 != null) {
                ((InterfaceC20867216eR) objLJFF3).LLIZLLLIL("livesdk_pk_rule_click", c1148580fsz3.LIZIZ, c1148580fsz3.LIZ);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
            }
        }
        if (view.getId() == R.id.m_i_res_0x7f0a5966) {
            C176L c176l = RandomPKAttentionFragment.Companion;
            RandomMatchCheckSource source = RandomMatchCheckSource.Setting;
            c176l.getClass();
            Intrinsics.checkNotNullParameter(source, "source");
            RandomPKAttentionFragment randomPKAttentionFragment = new RandomPKAttentionFragment();
            randomPKAttentionFragment.source = source;
            FragmentActivity fragmentActivity2 = (FragmentActivity) c176d.getContext();
            Intrinsics.checkNotNull(fragmentActivity2);
            FragmentManager supportFragmentManager2 = fragmentActivity2.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager2, "getSupportFragmentManager(...)");
            randomPKAttentionFragment.show(supportFragmentManager2, "randon_pk_attention_fragment");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + c176d.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.rev.im.pk.di.fra.AnchorInteractSettingFragment", "com_bytedance_android_live_revlink_impl_pk_dialog_fragment_AnchorInteractSettingFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton view, boolean z) {
        IRoom room;
        Map<String, String> mapEmptyMap;
        String str;
        String secUid;
        InterfaceC918970Zue interfaceC918970Zue;
        Map<String, String> mapEmptyMap2;
        String str2;
        String secUid2;
        InterfaceC918970Zue interfaceC918970Zue2;
        String secUid3;
        InterfaceC918970Zue interfaceC918970Zue3;
        String secUid4;
        InterfaceC918970Zue interfaceC918970Zue4;
        String secUid5;
        InterfaceC918970Zue interfaceC918970Zue5;
        String secUid6;
        InterfaceC918970Zue interfaceC918970Zue6;
        String secUid7;
        InterfaceC918970Zue interfaceC918970Zue7;
        String secUid8;
        InterfaceC918970Zue interfaceC918970Zue8;
        String secUid9;
        InterfaceC918970Zue interfaceC918970Zue9;
        int i;
        String secUid10;
        InterfaceC918970Zue interfaceC918970Zue10;
        String secUid11;
        InterfaceC918970Zue interfaceC918970Zue11;
        String secUid12;
        InterfaceC918970Zue interfaceC918970Zue12;
        String secUid13;
        InterfaceC918970Zue interfaceC918970Zue13;
        String secUid14;
        InterfaceC918970Zue interfaceC918970Zue14;
        String secUid15;
        InterfaceC918970Zue interfaceC918970Zue15;
        String secUid16;
        InterfaceC918970Zue interfaceC918970Zue16;
        int i2;
        String secUid17;
        InterfaceC918970Zue interfaceC918970Zue17;
        Intrinsics.checkNotNullParameter(view, "view");
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null) {
            room = interfaceC1642330sjM.getRoom();
        } else {
            room = null;
        }
        if (view.getId() == R.id.zmq) {
            HashMap map = new HashMap();
            map.put("is_turn_on", Boolean.valueOf(z));
            if (room != null) {
                InterfaceC20981816wv interfaceC20981816wvLIZ = C20954316sU.LIZ(InterfaceC20981816wv.LIZ);
                long id = room.getId();
                if (room.getOwner() != null) {
                    IBaseUser owner = room.getOwner();
                    Intrinsics.checkNotNull(owner);
                    secUid17 = owner.getSecUid();
                } else {
                    secUid17 = null;
                }
                Observable observableLJJIJLIJ = interfaceC20981816wvLIZ.LJJIJLIJ(0, secUid17, id, map);
                if (observableLJJIJLIJ != null && (interfaceC918970Zue17 = (InterfaceC918970Zue) observableLJJIJLIJ.as(vV())) != null) {
                    interfaceC918970Zue17.LIZJ(new AConsumerS130S0100000_43((Object) new AObjectS2S0010000_43(z, 9), 399), new AConsumerS182S0000000_19(29));
                }
            }
            ViewGroup viewGroup = this.o;
            Intrinsics.checkNotNull(viewGroup);
            if (z) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            viewGroup.setVisibility(i2);
            NV("pk", "all", z);
            return;
        }
        if (view.getId() == R.id.zmr) {
            HashMap map2 = new HashMap();
            map2.put("accept_union_recommend_invite", Boolean.valueOf(z));
            if (room != null) {
                InterfaceC20981816wv interfaceC20981816wvLIZ2 = C20954316sU.LIZ(InterfaceC20981816wv.LIZ);
                long id2 = room.getId();
                if (room.getOwner() != null) {
                    IBaseUser owner2 = room.getOwner();
                    Intrinsics.checkNotNull(owner2);
                    secUid16 = owner2.getSecUid();
                } else {
                    secUid16 = "";
                }
                Observable observableLJJIJLIJ2 = interfaceC20981816wvLIZ2.LJJIJLIJ(17, secUid16, id2, map2);
                if (observableLJJIJLIJ2 != null && (interfaceC918970Zue16 = (InterfaceC918970Zue) observableLJJIJLIJ2.as(vV())) != null) {
                    interfaceC918970Zue16.LIZJ(new AConsumerS130S0100000_43((Object) new AObjectS2S0010000_43(z, 11), 410), new AConsumerS182S0000000_19(28));
                }
            }
            NV("pk", "agent_recommend", z);
            return;
        }
        if (view.getId() == R.id.zms) {
            HashMap map3 = new HashMap();
            map3.put("accept_friend_invite", Boolean.valueOf(z));
            if (room != null) {
                InterfaceC20981816wv interfaceC20981816wvLIZ3 = C20954316sU.LIZ(InterfaceC20981816wv.LIZ);
                long id3 = room.getId();
                if (room.getOwner() != null) {
                    IBaseUser owner3 = room.getOwner();
                    Intrinsics.checkNotNull(owner3);
                    secUid15 = owner3.getSecUid();
                } else {
                    secUid15 = null;
                }
                Observable observableLJJIJLIJ3 = interfaceC20981816wvLIZ3.LJJIJLIJ(4, secUid15, id3, map3);
                if (observableLJJIJLIJ3 != null && (interfaceC918970Zue15 = (InterfaceC918970Zue) observableLJJIJLIJ3.as(vV())) != null) {
                    interfaceC918970Zue15.LIZJ(new AConsumerS130S0100000_43((Object) new AObjectS2S0010000_43(z, 17), 385), new AConsumerS182S0000000_19(14));
                }
            }
            NV("pk", "manual", z);
            return;
        }
        if (view.getId() == R.id.zmu) {
            HashMap map4 = new HashMap();
            map4.put("accept_popularity_rank_invite", Boolean.valueOf(z));
            if (room != null) {
                InterfaceC20981816wv interfaceC20981816wvLIZ4 = C20954316sU.LIZ(InterfaceC20981816wv.LIZ);
                long id4 = room.getId();
                if (room.getOwner() != null) {
                    IBaseUser owner4 = room.getOwner();
                    Intrinsics.checkNotNull(owner4);
                    secUid14 = owner4.getSecUid();
                } else {
                    secUid14 = null;
                }
                Observable observableLJJIJLIJ4 = interfaceC20981816wvLIZ4.LJJIJLIJ(9, secUid14, id4, map4);
                if (observableLJJIJLIJ4 != null && (interfaceC918970Zue14 = (InterfaceC918970Zue) observableLJJIJLIJ4.as(vV())) != null) {
                    interfaceC918970Zue14.LIZJ(new AConsumerS130S0100000_43((Object) new AObjectS2S0010000_43(z, 5), 386), new AConsumerS182S0000000_19(15));
                }
            }
            NV("pk", "popularly_rank", z);
            return;
        }
        if (view.getId() == R.id.zmt) {
            HashMap map5 = new HashMap();
            map5.put("accept_hourly_rank_invite", Boolean.valueOf(z));
            if (room != null) {
                InterfaceC20981816wv interfaceC20981816wvLIZ5 = C20954316sU.LIZ(InterfaceC20981816wv.LIZ);
                long id5 = room.getId();
                if (room.getOwner() != null) {
                    IBaseUser owner5 = room.getOwner();
                    Intrinsics.checkNotNull(owner5);
                    secUid13 = owner5.getSecUid();
                } else {
                    secUid13 = null;
                }
                Observable observableLJJIJLIJ5 = interfaceC20981816wvLIZ5.LJJIJLIJ(5, secUid13, id5, map5);
                if (observableLJJIJLIJ5 != null && (interfaceC918970Zue13 = (InterfaceC918970Zue) observableLJJIJLIJ5.as(vV())) != null) {
                    interfaceC918970Zue13.LIZJ(new AConsumerS130S0100000_43((Object) new AObjectS2S0010000_43(z, 6), 391), new AConsumerS182S0000000_19(17));
                }
            }
            NV("pk", "hourly_rank", z);
            return;
        }
        if (view.getId() == R.id.zmv) {
            HashMap map6 = new HashMap();
            map6.put("accept_not_follower_invite", Boolean.valueOf(z));
            if (room != null) {
                InterfaceC20981816wv interfaceC20981816wvLIZ6 = C20954316sU.LIZ(InterfaceC20981816wv.LIZ);
                long id6 = room.getId();
                if (room.getOwner() != null) {
                    IBaseUser owner6 = room.getOwner();
                    Intrinsics.checkNotNull(owner6);
                    secUid12 = owner6.getSecUid();
                } else {
                    secUid12 = null;
                }
                Observable observableLJJIJLIJ6 = interfaceC20981816wvLIZ6.LJJIJLIJ(1, secUid12, id6, map6);
                if (observableLJJIJLIJ6 != null && (interfaceC918970Zue12 = (InterfaceC918970Zue) observableLJJIJLIJ6.as(vV())) != null) {
                    interfaceC918970Zue12.LIZJ(new AConsumerS130S0100000_43((Object) new AObjectS2S0010000_43(z, 8), 396), new AConsumerS182S0000000_19(19));
                }
            }
            NV("pk", "recommend_search", z);
            return;
        }
        if (view.getId() == R.id.zm__res_0x7f0aa72e) {
            HashMap map7 = new HashMap();
            map7.put("allow_gift_to_other_anchors", Boolean.valueOf(z));
            if (room == null) {
                return;
            }
            InterfaceC20981816wv interfaceC20981816wvLIZ7 = C20954316sU.LIZ(InterfaceC20981816wv.LIZ);
            long id7 = room.getId();
            if (room.getOwner() != null) {
                IBaseUser owner7 = room.getOwner();
                Intrinsics.checkNotNull(owner7);
                secUid11 = owner7.getSecUid();
            } else {
                secUid11 = null;
            }
            Observable observableLJJIJLIJ7 = interfaceC20981816wvLIZ7.LJJIJLIJ(2, secUid11, id7, map7);
            if (observableLJJIJLIJ7 == null || (interfaceC918970Zue11 = (InterfaceC918970Zue) observableLJJIJLIJ7.as(vV())) == null) {
                return;
            }
            interfaceC918970Zue11.LIZJ(new AConsumerS130S0100000_43((Object) new AObjectS23S0210000_32(room, this, z, 0), 397), new AConsumerS182S0000000_19(21));
            return;
        }
        if (view.getId() == R.id.znb) {
            HashMap map8 = new HashMap();
            map8.put("is_turn_on", Boolean.valueOf(z));
            if (room != null) {
                InterfaceC20981816wv interfaceC20981816wvLIZ8 = C20954316sU.LIZ(InterfaceC20981816wv.LIZ);
                long id8 = room.getId();
                if (room.getOwner() != null) {
                    IBaseUser owner8 = room.getOwner();
                    Intrinsics.checkNotNull(owner8);
                    secUid10 = owner8.getSecUid();
                } else {
                    secUid10 = null;
                }
                Observable observableLJJIZ = interfaceC20981816wvLIZ8.LJJIZ(0, secUid10, id8, map8);
                if (observableLJJIZ != null && (interfaceC918970Zue10 = (InterfaceC918970Zue) observableLJJIZ.as(vV())) != null) {
                    interfaceC918970Zue10.LIZJ(new AConsumerS130S0100000_43((Object) new AObjectS2S0010000_43(z, 12), 404), new AConsumerS182S0000000_19(23));
                }
            }
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            JV(i);
            NV("connection", "all", z);
            return;
        }
        if (view.getId() == R.id.znd) {
            HashMap map9 = new HashMap();
            map9.put("accept_multi_linkmic", Boolean.valueOf(z));
            if (room == null) {
                return;
            }
            InterfaceC20981816wv interfaceC20981816wvLIZ9 = C20954316sU.LIZ(InterfaceC20981816wv.LIZ);
            long id9 = room.getId();
            if (room.getOwner() != null) {
                IBaseUser owner9 = room.getOwner();
                Intrinsics.checkNotNull(owner9);
                secUid9 = owner9.getSecUid();
            } else {
                secUid9 = null;
            }
            Observable observableLJJIZ2 = interfaceC20981816wvLIZ9.LJJIZ(1, secUid9, id9, map9);
            if (observableLJJIZ2 == null || (interfaceC918970Zue9 = (InterfaceC918970Zue) observableLJJIZ2.as(vV())) == null) {
                return;
            }
            interfaceC918970Zue9.LIZJ(new AConsumerS130S0100000_43((Object) new AObjectS2S0010000_43(z, 14), 407), new AConsumerS182S0000000_19(25));
            return;
        }
        if (view.getId() == R.id.zne) {
            HashMap map10 = new HashMap();
            map10.put("accept_not_follower_invite", Boolean.valueOf(z));
            if (room == null) {
                return;
            }
            InterfaceC20981816wv interfaceC20981816wvLIZ10 = C20954316sU.LIZ(InterfaceC20981816wv.LIZ);
            long id10 = room.getId();
            if (room.getOwner() != null) {
                IBaseUser owner10 = room.getOwner();
                Intrinsics.checkNotNull(owner10);
                secUid8 = owner10.getSecUid();
            } else {
                secUid8 = null;
            }
            Observable observableLJJIZ3 = interfaceC20981816wvLIZ10.LJJIZ(2, secUid8, id10, map10);
            if (observableLJJIZ3 == null || (interfaceC918970Zue8 = (InterfaceC918970Zue) observableLJJIZ3.as(vV())) == null) {
                return;
            }
            interfaceC918970Zue8.LIZJ(new AConsumerS130S0100000_43((Object) new AObjectS2S0010000_43(z, 16), 409), new AConsumerS182S0000000_19(27));
            return;
        }
        if (view.getId() == R.id.zml) {
            HashMap map11 = new HashMap();
            map11.put("accept_friend_invite", Boolean.valueOf(z));
            if (room != null) {
                InterfaceC20981816wv interfaceC20981816wvLIZ11 = C20954316sU.LIZ(InterfaceC20981816wv.LIZ);
                long id11 = room.getId();
                if (room.getOwner() != null) {
                    IBaseUser owner11 = room.getOwner();
                    Intrinsics.checkNotNull(owner11);
                    secUid7 = owner11.getSecUid();
                } else {
                    secUid7 = null;
                }
                Observable observableLJJIZ4 = interfaceC20981816wvLIZ11.LJJIZ(4, secUid7, id11, map11);
                if (observableLJJIZ4 != null && (interfaceC918970Zue7 = (InterfaceC918970Zue) observableLJJIZ4.as(vV())) != null) {
                    interfaceC918970Zue7.LIZJ(new AConsumerS130S0100000_43((Object) new AObjectS2S0010000_43(z, 18), 384), new AConsumerS182S0000000_19(13));
                }
            }
            NV("connection", "manual", z);
            return;
        }
        if (view.getId() == R.id.zmm) {
            HashMap map12 = new HashMap();
            map12.put("accept_hourly_rank_invite", Boolean.valueOf(z));
            if (room != null) {
                InterfaceC20981816wv interfaceC20981816wvLIZ12 = C20954316sU.LIZ(InterfaceC20981816wv.LIZ);
                long id12 = room.getId();
                if (room.getOwner() != null) {
                    IBaseUser owner12 = room.getOwner();
                    Intrinsics.checkNotNull(owner12);
                    secUid6 = owner12.getSecUid();
                } else {
                    secUid6 = null;
                }
                Observable observableLJJIZ5 = interfaceC20981816wvLIZ12.LJJIZ(5, secUid6, id12, map12);
                if (observableLJJIZ5 != null && (interfaceC918970Zue6 = (InterfaceC918970Zue) observableLJJIZ5.as(vV())) != null) {
                    interfaceC918970Zue6.LIZJ(new AConsumerS130S0100000_43((Object) new AObjectS2S0010000_43(z, 4), 388), new AConsumerS182S0000000_19(16));
                }
            }
            NV("connection", "hourly_rank", z);
            return;
        }
        if (view.getId() == R.id.zmo) {
            HashMap map13 = new HashMap();
            map13.put("accept_popularity_rank_invite", Boolean.valueOf(z));
            if (room != null) {
                InterfaceC20981816wv interfaceC20981816wvLIZ13 = C20954316sU.LIZ(InterfaceC20981816wv.LIZ);
                long id13 = room.getId();
                if (room.getOwner() != null) {
                    IBaseUser owner13 = room.getOwner();
                    Intrinsics.checkNotNull(owner13);
                    secUid5 = owner13.getSecUid();
                } else {
                    secUid5 = null;
                }
                Observable observableLJJIZ6 = interfaceC20981816wvLIZ13.LJJIZ(6, secUid5, id13, map13);
                if (observableLJJIZ6 != null && (interfaceC918970Zue5 = (InterfaceC918970Zue) observableLJJIZ6.as(vV())) != null) {
                    interfaceC918970Zue5.LIZJ(new AConsumerS130S0100000_43((Object) new AObjectS2S0010000_43(z, 7), 393), new AConsumerS182S0000000_19(18));
                }
            }
            NV("connection", "popularly_rank", z);
            return;
        }
        if (view.getId() == R.id.zmp) {
            HashMap map14 = new HashMap();
            map14.put("accept_recommend_search_invite", Boolean.valueOf(z));
            if (room != null) {
                InterfaceC20981816wv interfaceC20981816wvLIZ14 = C20954316sU.LIZ(InterfaceC20981816wv.LIZ);
                long id14 = room.getId();
                if (room.getOwner() != null) {
                    IBaseUser owner14 = room.getOwner();
                    Intrinsics.checkNotNull(owner14);
                    secUid4 = owner14.getSecUid();
                } else {
                    secUid4 = null;
                }
                Observable observableLJJIZ7 = interfaceC20981816wvLIZ14.LJJIZ(7, secUid4, id14, map14);
                if (observableLJJIZ7 != null && (interfaceC918970Zue4 = (InterfaceC918970Zue) observableLJJIZ7.as(vV())) != null) {
                    interfaceC918970Zue4.LIZJ(new AConsumerS130S0100000_43((Object) new AObjectS2S0010000_43(z, 10), 398), new AConsumerS182S0000000_19(20));
                }
            }
            NV("connection", "recommend_search", z);
            return;
        }
        if (view.getId() == R.id.zm7) {
            HashMap map15 = new HashMap();
            map15.put("allow_gift_to_other_anchors", Boolean.valueOf(z));
            if (room == null) {
                return;
            }
            InterfaceC20981816wv interfaceC20981816wvLIZ15 = C20954316sU.LIZ(InterfaceC20981816wv.LIZ);
            long id15 = room.getId();
            if (room.getOwner() != null) {
                IBaseUser owner15 = room.getOwner();
                Intrinsics.checkNotNull(owner15);
                secUid3 = owner15.getSecUid();
            } else {
                secUid3 = null;
            }
            Observable observableLJJIZ8 = interfaceC20981816wvLIZ15.LJJIZ(3, secUid3, id15, map15);
            if (observableLJJIZ8 == null || (interfaceC918970Zue3 = (InterfaceC918970Zue) observableLJJIZ8.as(vV())) == null) {
                return;
            }
            interfaceC918970Zue3.LIZJ(new AConsumerS130S0100000_43((Object) new AObjectS23S0210000_32(room, this, z, 1), 401), new AConsumerS182S0000000_19(22));
            return;
        }
        if (view.getId() == R.id.zm4) {
            HashMap map16 = new HashMap();
            map16.put("accept_big_small_layout", Boolean.valueOf(z));
            if (room != null) {
                InterfaceC20981816wv interfaceC20981816wvLIZ16 = C20954316sU.LIZ(InterfaceC20981816wv.LIZ);
                long id16 = room.getId();
                if (room.getOwner() != null) {
                    IBaseUser owner16 = room.getOwner();
                    Intrinsics.checkNotNull(owner16);
                    secUid2 = owner16.getSecUid();
                } else {
                    secUid2 = null;
                }
                Observable observableLJJIZ9 = interfaceC20981816wvLIZ16.LJJIZ(8, secUid2, id16, map16);
                if (observableLJJIZ9 != null && (interfaceC918970Zue2 = (InterfaceC918970Zue) observableLJJIZ9.as(vV())) != null) {
                    interfaceC918970Zue2.LIZJ(new AConsumerS130S0100000_43((Object) new AObjectS2S0010000_43(z, 13), 405), new AConsumerS182S0000000_19(24));
                }
            }
            HashMap map17 = new HashMap();
            C20903316kG c20903316kGLJJJJIZL = C20901916k2.LJJJJIZL();
            if (c20903316kGLJJJJIZL != null) {
                mapEmptyMap2 = c20903316kGLJJJJIZL.LJI();
            } else {
                mapEmptyMap2 = MapsKt__MapsKt.emptyMap();
            }
            map17.putAll(mapEmptyMap2);
            if (z) {
                str2 = "open";
            } else {
                str2 = "close";
            }
            map17.put("click_type", str2);
            C1148580fsz c1148580fsz = new C1148580fsz();
            new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map17);
            C20936016pX c20936016pX = new C20936016pX();
            c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
            c20936016pX.LIZIZ(LogCommon.ROOM);
            ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF != null) {
                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_connection_default_enlarge_item_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
        }
        if (view.getId() != R.id.zm3) {
            return;
        }
        HashMap map18 = new HashMap();
        map18.put("auto_start_prop_card", Boolean.valueOf(z));
        if (room != null) {
            InterfaceC20981816wv interfaceC20981816wvLIZ17 = C20954316sU.LIZ(InterfaceC20981816wv.LIZ);
            long id17 = room.getId();
            if (room.getOwner() != null) {
                IBaseUser owner17 = room.getOwner();
                Intrinsics.checkNotNull(owner17);
                secUid = owner17.getSecUid();
            } else {
                secUid = null;
            }
            Observable observableLJJIZ10 = interfaceC20981816wvLIZ17.LJJIZ(9, secUid, id17, map18);
            if (observableLJJIZ10 != null && (interfaceC918970Zue = (InterfaceC918970Zue) observableLJJIZ10.as(vV())) != null) {
                interfaceC918970Zue.LIZJ(new AConsumerS130S0100000_43((Object) new AObjectS2S0010000_43(z, 15), 408), new AConsumerS182S0000000_19(26));
            }
        }
        HashMap map19 = new HashMap();
        C20903316kG c20903316kGLJJJJIZL2 = C20901916k2.LJJJJIZL();
        if (c20903316kGLJJJJIZL2 != null) {
            mapEmptyMap = c20903316kGLJJJJIZL2.LJI();
        } else {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        map19.putAll(mapEmptyMap);
        if (z) {
            str = "on";
        } else {
            str = "off";
        }
        map19.put("switch", str);
        C1148580fsz c1148580fsz2 = new C1148580fsz();
        new C1148680ft9(c1148580fsz2.LIZ).LIZIZ(map19);
        C20936016pX c20936016pX2 = new C20936016pX();
        c20936016pX2.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        c20936016pX2.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz2.LIZIZ).addAll(c20936016pX2.LIZ);
        RevenueGlobalScope.Companion companion2 = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF2 = ScopeManager.LJFF(companion2, InterfaceC20867216eR.class);
        if (objLJFF2 != null) {
            ((InterfaceC20867216eR) objLJFF2).LLIZLLLIL("livesdk_connection_buffer_card_use_setting_click", c1148580fsz2.LIZIZ, c1148580fsz2.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public static void NV(String str, String str2, boolean z) {
        String str3;
        IRoom room;
        HashMap map = new HashMap();
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null && (room = interfaceC1642330sjM.getRoom()) != null) {
            String anchorId = room.getAnchorId();
            anchorId.toString();
            map.put("anchor_id", anchorId);
            map.put("room_id", String.valueOf(room.getId()));
        }
        map.put("setting_partition", str);
        map.put("setting_sub_partition", str2);
        if (z) {
            str3 = "on";
        } else {
            str3 = "off";
        }
        map.put("switch", str3);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_anchor_interation_invitation_setting_switch", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Map<String, String> mapEmptyMap;
        IRoom room;
        InterfaceC918970Zue interfaceC918970Zue;
        InterfaceC918970Zue interfaceC918970Zue2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3ba6, viewGroup, false);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.yep);
        this.g = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.nps);
        this.h = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._1rd_res_0x7f0ab47e);
        this.j = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._1rl_res_0x7f0ab486);
        this.k = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.mmx);
        this.l = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._1rc_res_0x7f0ab47d);
        this.f4365m = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.mmw);
        this.p = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.iuk);
        this.y = (Switch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zm3);
        this.o = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.pn_);
        this.r = (Switch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zmq);
        this.s = (Switch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zmr);
        this.f4366t = (Switch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zms);
        this.u = (Switch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zmu);
        this.v = (Switch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zmt);
        this.w = (Switch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zmv);
        this.q = (Switch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zm__res_0x7f0aa72e);
        this.B = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.iuv);
        this.C = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.iuj);
        this.D = (Switch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.znb);
        this.E = (Switch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.znd);
        this.F = (Switch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zne);
        this.G = (Switch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zm4);
        this.H = (Switch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zm7);
        this.A = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.pcn);
        this.I = (Switch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zml);
        this.f4363J = (Switch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zmm);
        this.K = (Switch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zmo);
        this.L = (Switch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zmp);
        this.f4364O = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tfx);
        this.n = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.m_i_res_0x7f0a5966);
        this.z = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._1_9_res_0x7f0ab812);
        this.N = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._1_8_res_0x7f0ab811);
        if (this.P) {
            TextView textView = this.z;
            if (textView != null) {
                textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f118ec6));
            }
            TextView textView2 = this.N;
            if (textView2 != null) {
                textView2.setText(C1621630sBy.LJJIII(R.string.__res_0x7f118eb7));
            }
        } else {
            TextView textView3 = this.z;
            if (textView3 != null) {
                textView3.setText(C1621630sBy.LJJIII(R.string.__res_0x7f118ec4));
            }
            TextView textView4 = this.N;
            if (textView4 != null) {
                textView4.setText(C1621630sBy.LJJIII(R.string.__res_0x7f118eb5));
            }
        }
        this.x = true;
        this.M = true;
        AnonymousClass1701 anonymousClass1701 = AnonymousClass1701.LIZ;
        anonymousClass1701.getClass();
        if (!((Boolean) AnonymousClass1701.LJJJ.getValue(anonymousClass1701, AnonymousClass1701.LIZIZ[38])).booleanValue() && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.iuh)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        if (C20952016s7.LIZ.LIZ(isMobileHorizontal())) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.iui).setVisibility(0);
            ((RevScrollListenerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.sxi)).setScrollListener(new C09DN() { // from class: X.16eF
                @Override // X.C09DN
                public final void LIZ(int i) {
                    Map<String, String> mapEmptyMap2;
                    C176D c176d = this.LIZ;
                    if (!c176d.Q) {
                        float fLIZIZ = i + C1621630sBy.LIZIZ(c176d.wV() - 56);
                        C176D c176d2 = this.LIZ;
                        View view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                        Intrinsics.checkNotNull(view);
                        c176d2.getClass();
                        if (fLIZIZ > GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ov1).getY() + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iui).getY()) {
                            HashMap map = new HashMap();
                            C20903316kG c20903316kGLJJJJIZL = C20901916k2.LJJJJIZL();
                            if (c20903316kGLJJJJIZL != null) {
                                mapEmptyMap2 = c20903316kGLJJJJIZL.LJI();
                            } else {
                                mapEmptyMap2 = MapsKt__MapsKt.emptyMap();
                            }
                            map.putAll(mapEmptyMap2);
                            C1148580fsz c1148580fsz = new C1148580fsz();
                            new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
                            C20936016pX c20936016pX = new C20936016pX();
                            c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
                            c20936016pX.LIZIZ(LogCommon.ROOM);
                            ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
                            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
                            ScopeManager.LIZ.getClass();
                            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
                            if (objLJFF != null) {
                                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_connection_default_enlarge_item_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                                this.LIZ.Q = true;
                                return;
                            }
                            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
                        }
                    }
                }
            });
        }
        TimonTransmit.android_view_View_post(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ARunnableS174S0200000_43(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, 5));
        MV();
        KV();
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null && (room = interfaceC1642330sjM.getRoom()) != null) {
            if (room.isLiveTypeAudio() && !C21000716zy.LIZ.LIZJ()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ov1).setVisibility(8);
            }
            C20984516xM c20984516xM = InterfaceC20981816wv.LIZ;
            InterfaceC20981816wv interfaceC20981816wvLIZ = C20954316sU.LIZ(c20984516xM);
            long id = room.getId();
            IBaseUser owner = room.getOwner();
            Intrinsics.checkNotNull(owner);
            String secUid = owner.getSecUid();
            IBaseUser owner2 = room.getOwner();
            Intrinsics.checkNotNull(owner2);
            Observable observableLJJIL = interfaceC20981816wvLIZ.LJJIL(0, id, secUid, C1639270seQ.LIZ(owner2));
            if (observableLJJIL != null && (interfaceC918970Zue2 = (InterfaceC918970Zue) observableLJJIL.as(vV())) != null) {
                interfaceC918970Zue2.LIZJ(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 196), 411), new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(100), 406));
            }
            InterfaceC20981816wv interfaceC20981816wvLIZ2 = C20954316sU.LIZ(c20984516xM);
            long id2 = room.getId();
            IBaseUser owner3 = room.getOwner();
            Intrinsics.checkNotNull(owner3);
            Observable<ExtraResponse<IAnchorLinkSettings, Extra>> anchorLinkSetting = interfaceC20981816wvLIZ2.getAnchorLinkSetting(id2, owner3.getSecUid());
            if (anchorLinkSetting != null && (interfaceC918970Zue = (InterfaceC918970Zue) anchorLinkSetting.as(vV())) != null) {
                interfaceC918970Zue.LIZJ(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 192), 392), new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(99), 395));
            }
        }
        Switch r0 = this.r;
        if (r0 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(r0, this);
        }
        Switch r02 = this.s;
        if (r02 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(r02, this);
        }
        Switch r03 = this.f4366t;
        if (r03 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(r03, this);
        }
        Switch r04 = this.u;
        if (r04 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(r04, this);
        }
        Switch r05 = this.v;
        if (r05 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(r05, this);
        }
        Switch r06 = this.w;
        if (r06 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(r06, this);
        }
        Switch r07 = this.q;
        if (r07 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(r07, this);
        }
        Switch r08 = this.D;
        if (r08 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(r08, this);
        }
        Switch r09 = this.E;
        if (r09 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(r09, this);
        }
        Switch r010 = this.F;
        if (r010 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(r010, this);
        }
        Switch r011 = this.G;
        if (r011 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(r011, this);
        }
        Switch r012 = this.H;
        if (r012 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(r012, this);
        }
        Switch r013 = this.I;
        if (r013 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(r013, this);
        }
        Switch r014 = this.f4363J;
        if (r014 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(r014, this);
        }
        Switch r015 = this.K;
        if (r015 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(r015, this);
        }
        Switch r016 = this.L;
        if (r016 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(r016, this);
        }
        Switch r017 = this.y;
        if (r017 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(r017, this);
        }
        TextView textView5 = this.f;
        if (textView5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView5, this);
        }
        TextView textView6 = this.f;
        if (textView6 != null) {
            textView6.setText(convertTime(((C176A) this.e).LJ()));
        }
        ImageView imageView = this.g;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, this);
        }
        TextView textView7 = this.h;
        if (textView7 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView7, this);
        }
        ImageView imageView2 = this.k;
        if (imageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, this);
        }
        TextView textView8 = this.l;
        if (textView8 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView8, this);
        }
        ImageView imageView3 = this.f4365m;
        if (imageView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView3, this);
        }
        TextView textView9 = this.f4364O;
        if (textView9 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView9, this);
        }
        ImageView imageView4 = this.n;
        if (imageView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView4, this);
        }
        TextView textView10 = this.h;
        if (textView10 != null) {
            textView10.setText("0");
        }
        TextView textView11 = this.l;
        if (textView11 != null) {
            textView11.setText("0");
        }
        UIUtils.setViewVisibility(this.f4364O, 8);
        C1148580fsz c1148580fsz = new C1148580fsz();
        C1148680ft9 c1148680ft9 = new C1148680ft9(c1148580fsz.LIZ);
        c1148680ft9.LIZIZ(IV());
        C20903316kG c20903316kGLJJJJIZL = C20901916k2.LJJJJIZL();
        if (c20903316kGLJJJJIZL != null) {
            mapEmptyMap = c20903316kGLJJJJIZL.LJI();
        } else {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        c1148680ft9.LIZIZ(mapEmptyMap);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_anchor_interactive_settings_panel_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }
}
