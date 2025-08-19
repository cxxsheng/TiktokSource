package X;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.drawable.RotatingDrawable;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.homepage.tab.util.ViewExtKt;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.header.ActionHandler;
import com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.header.ActionType;
import com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.header.MobType;
import com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.model.PadVideoAppointmentRepository;
import com.ss.android.ugc.aweme.pad_impl.channel.common.config.PadChannelCardDataType;
import com.ss.android.ugc.aweme.pad_impl.channel.widget.OverScrollRecyclerView;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.EventBus;

/* renamed from: X.10AW, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10AW implements InterfaceC19245210At {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZ;

    @SerializedName("is_title_bold")
    public final boolean LIZIZ;

    @SerializedName("icon")
    public final String LIZJ;

    @SerializedName("new_button_list")
    public ArrayList<C19244210Aj> LIZLLL;

    @SerializedName("button_list")
    public final ArrayList<C0CYJ> LJ;

    @SerializedName("schema")
    public final String LJFF;

    @SerializedName("item_padding")
    public final Integer LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10AW)) {
            return false;
        }
        C10AW c10aw = (C10AW) obj;
        return Intrinsics.areEqual(this.LIZ, c10aw.LIZ) && this.LIZIZ == c10aw.LIZIZ && Intrinsics.areEqual(this.LIZJ, c10aw.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c10aw.LIZLLL) && Intrinsics.areEqual(this.LJ, c10aw.LJ) && Intrinsics.areEqual(this.LJFF, c10aw.LJFF) && Intrinsics.areEqual(this.LJI, c10aw.LJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        ArrayList<C19244210Aj> arrayList = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        ArrayList<C0CYJ> arrayList2 = this.LJ;
        int iHashCode4 = (iHashCode3 + (arrayList2 == null ? 0 : arrayList2.hashCode())) * 31;
        String str3 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.LJI;
        return iHashCode5 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GridNormalHeader(title=");
        sb.append(this.LIZ);
        sb.append(", isTitleBold=");
        sb.append(this.LIZIZ);
        sb.append(", icon=");
        sb.append(this.LIZJ);
        sb.append(", newButtonLists=");
        sb.append(this.LIZLLL);
        sb.append(", buttonLists=");
        sb.append(this.LJ);
        sb.append(", schema=");
        sb.append(this.LJFF);
        sb.append(", itemPadding=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ArrayList<C0CYJ> LIZIZ() {
        return this.LJ;
    }

    public final ArrayList<C19244210Aj> LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LJFF;
    }

    public final boolean LJ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC19245210At
    public final String getIcon() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC19245210At
    public final String getTitle() {
        return this.LIZ;
    }

    public C10AW() {
        this(null, false, null, null, null, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
    }

    public final void LJFF(ArrayList<C19244210Aj> arrayList) {
        this.LIZLLL = arrayList;
    }

    public C10AW(String str, boolean z, String str2, ArrayList<C19244210Aj> arrayList, ArrayList<C0CYJ> arrayList2, String str3, Integer num) {
        this.LIZ = str;
        this.LIZIZ = z;
        this.LIZJ = str2;
        this.LIZLLL = arrayList;
        this.LJ = arrayList2;
        this.LJFF = str3;
        this.LJI = num;
    }

    public final Map LIZ(final boolean z, ViewGroup parentView, final String mSectionName, final C10CJ mPageKey, final C10CJ mFromPage, final ArrayList arrayList, final PadVideoAppointmentRepository padVideoAppointmentRepository, final OverScrollRecyclerView overScrollRecyclerView, final String str, final Function1 function1, int i) throws NumberFormatException {
        int i2;
        String strLIZ;
        int i3;
        int type;
        int type2;
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        Intrinsics.checkNotNullParameter(mSectionName, "mSectionName");
        Intrinsics.checkNotNullParameter(mPageKey, "mPageKey");
        Intrinsics.checkNotNullParameter(mFromPage, "mFromPage");
        ArrayList<C19244210Aj> arrayList2 = this.LIZLLL;
        HashMap map = null;
        if (arrayList2 != null) {
            Iterator<C19244210Aj> it = arrayList2.iterator();
            while (it.hasNext()) {
                C19244210Aj next = it.next();
                Context context = parentView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                final View viewLIZ = next.LIZ(i, context, z);
                if (viewLIZ != null) {
                    map = new HashMap();
                    C19243810Af c19243810AfLIZIZ = next.LIZIZ();
                    if (c19243810AfLIZIZ != null && (strLIZ = c19243810AfLIZIZ.LIZ()) != null) {
                        C10AY c10ay = new C10AY();
                        Uri uri = Uri.parse(strLIZ);
                        if (!Intrinsics.areEqual(uri.getAuthority(), "button_action")) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("ActionHandler parse invalid action: ");
                            sb.append(uri);
                            ALog.e("ActionHandler", StringBuilderCache.release(sb));
                        } else {
                            Set<String> queryParameterNames = uri.getQueryParameterNames();
                            Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
                            for (String str2 : queryParameterNames) {
                                if (str2 != null) {
                                    int iHashCode = str2.hashCode();
                                    if (iHashCode != -907987551) {
                                        if (iHashCode != -681574119) {
                                            if (iHashCode == 1583758243 && str2.equals("action_type")) {
                                                String queryParameter = uri.getQueryParameter(str2);
                                                if (queryParameter != null) {
                                                    type = Integer.parseInt(queryParameter);
                                                } else {
                                                    type = ActionType.NO_MATCH.getType();
                                                }
                                                ActionType.Companion.getClass();
                                                ActionType actionType = ActionType.APPOINTMENT;
                                                if (type != actionType.getType()) {
                                                    actionType = ActionType.REFRESH;
                                                    if (type != actionType.getType()) {
                                                        actionType = ActionType.SCHEMA;
                                                        if (type != actionType.getType()) {
                                                            actionType = ActionType.REFRESH_OVER;
                                                            if (type != actionType.getType()) {
                                                                actionType = ActionType.NO_MATCH;
                                                            }
                                                        }
                                                    }
                                                }
                                                c10ay.LIZ(actionType);
                                            }
                                        } else if (str2.equals("mob_type")) {
                                            String queryParameter2 = uri.getQueryParameter(str2);
                                            if (queryParameter2 != null) {
                                                type2 = Integer.parseInt(queryParameter2);
                                            } else {
                                                type2 = MobType.NO_MATCH.getType();
                                            }
                                            MobType.Companion.getClass();
                                            MobType mobType = MobType.HISTORY_IC_CLICK;
                                            if (type2 != mobType.getType()) {
                                                mobType = MobType.FAVORITE_IC_CLICK;
                                                if (type2 != mobType.getType()) {
                                                    mobType = MobType.DOWNLOAD_IC_CLICK;
                                                    if (type2 != mobType.getType()) {
                                                        mobType = MobType.MORE_CLICK;
                                                        if (type2 != mobType.getType()) {
                                                            mobType = MobType.NEW_YEAR_SHOW;
                                                            if (type2 != mobType.getType()) {
                                                                mobType = MobType.LIMITED_TIME_FREE;
                                                                if (type2 != mobType.getType()) {
                                                                    mobType = MobType.AWEME_MORE_CLICK;
                                                                    if (type2 != mobType.getType()) {
                                                                        mobType = MobType.VIEW_ALL_CLICK;
                                                                        if (type2 != mobType.getType()) {
                                                                            mobType = MobType.REFRESH_CLICK;
                                                                            if (type2 != mobType.getType()) {
                                                                                mobType = MobType.NO_MATCH;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            c10ay.LIZJ(mobType);
                                        }
                                    } else if (str2.equals("schema")) {
                                        String queryParameter3 = uri.getQueryParameter(str2);
                                        if (queryParameter3 == null) {
                                            queryParameter3 = "";
                                        }
                                        c10ay.LIZLLL(queryParameter3);
                                    }
                                }
                            }
                            final ActionHandler actionHandler = c10ay.LIZ;
                            if (actionHandler != null) {
                                map.put(actionHandler.LJFF, actionHandler);
                                if (actionHandler.LJ) {
                                    i3 = 1;
                                } else {
                                    actionHandler.LIZ = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.nxa);
                                    actionHandler.LIZJ = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.title);
                                    actionHandler.LIZLLL = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.da7);
                                    actionHandler.LIZIZ = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.r0c);
                                    EventBus.getDefault().register(viewLIZ);
                                    i3 = 1;
                                    actionHandler.LJ = true;
                                }
                                int i4 = C19243310Aa.LIZ[actionHandler.LJFF.ordinal()];
                                if (i4 != i3) {
                                    if (i4 != 2) {
                                        if (i4 == 3) {
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLIZ, new View.OnClickListener() { // from class: X.10A6
                                                @Override // android.view.View.OnClickListener
                                                public final void onClick(View view) throws UnsupportedEncodingException {
                                                    ViewEventTracker.onViewClick(view);
                                                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                                        LIZ(this, view);
                                                    } else {
                                                        OperateMonitor.onClick(view, C10A6.class.getName());
                                                        LIZ(this, view);
                                                    }
                                                }

                                                public static void LIZ(C10A6 c10a6, View view) throws UnsupportedEncodingException {
                                                    Object adapter;
                                                    C19244810Ap c19244810Ap;
                                                    List<C19244810Ap> listLLLILZJ;
                                                    String simpleName = null;
                                                    if (!NoDoubleClickUtils.isDoubleClick(viewLIZ)) {
                                                        Bundle bundle = new Bundle();
                                                        ActionHandler actionHandler2 = actionHandler;
                                                        String string = actionHandler2.LJII;
                                                        if (actionHandler2.LJI == MobType.FAVORITE_IC_CLICK) {
                                                            bundle.putInt("user_favorites_type_key", 7);
                                                        }
                                                        if (SetsKt__SetsKt.setOf((Object[]) new MobType[]{MobType.HISTORY_IC_CLICK, MobType.DOWNLOAD_IC_CLICK}).contains(actionHandler.LJI)) {
                                                            string = Uri.parse(string).buildUpon().appendQueryParameter("enter_from", C10CL.LIZ(mPageKey, mFromPage)).build().toString();
                                                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                                        }
                                                        if (actionHandler.LJI == MobType.MORE_CLICK) {
                                                            string = Uri.parse(string).buildUpon().appendQueryParameter("enable_light", String.valueOf(Intrinsics.areEqual(Boolean.valueOf(z), Boolean.TRUE) ? 1 : 0)).build().toString();
                                                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                                        }
                                                        if (actionHandler.LJI == MobType.AWEME_MORE_CLICK) {
                                                            RecyclerView recyclerView = overScrollRecyclerView;
                                                            ArrayList<C19244810Ap> arrayList3 = arrayList;
                                                            C10CJ c10cj = mPageKey;
                                                            String str3 = mSectionName;
                                                            String str4 = str;
                                                            ArrayList arrayList4 = new ArrayList();
                                                            if (recyclerView != null) {
                                                                adapter = recyclerView.getAdapter();
                                                            } else {
                                                                adapter = null;
                                                            }
                                                            C10AG c10ag = (C10AG) adapter;
                                                            if (c10ag != null && (listLLLILZJ = c10ag.LLLILZJ()) != null) {
                                                                int size = listLLLILZJ.size();
                                                                for (int i5 = 0; i5 < size; i5++) {
                                                                    if (listLLLILZJ.get(i5).LJII() == PadChannelCardDataType.AWEME.getValue()) {
                                                                        Object objLIZJ = listLLLILZJ.get(i5).LIZJ();
                                                                        if ((objLIZJ instanceof Aweme) && objLIZJ != null) {
                                                                            arrayList4.add(objLIZJ);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            int size2 = arrayList4.size();
                                                            if (arrayList4.size() > 6) {
                                                                arrayList4.removeAll(arrayList4.subList(0, 6));
                                                            }
                                                            String str5 = c10cj.LIZ;
                                                            if (str4 == null) {
                                                                str4 = "";
                                                            }
                                                            C562600LvD.LIZ = new C10BG(arrayList4, str5, str4, size2);
                                                            if (arrayList3 != null && (((c19244810Ap = (C19244810Ap) CollectionsKt___CollectionsKt.getOrNull(arrayList3, 6)) != null || (c19244810Ap = (C19244810Ap) CollectionsKt___CollectionsKt.getOrNull(arrayList3, 0)) != null) && recyclerView != null)) {
                                                                C10CE c10ce = C10CE.LIZ;
                                                                Context context2 = recyclerView.getContext();
                                                                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                                                                Integer numLJIIIIZZ = c19244810Ap.LJIIIIZZ();
                                                                c10ce.getClass();
                                                                C10CE.LJIILIIL(context2, c19244810Ap, c10cj, str3, c10cj, numLJIIIIZZ, null, null);
                                                            }
                                                        } else {
                                                            String str6 = mPageKey.LIZ;
                                                            String str7 = mSectionName;
                                                            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(viewLIZ.getContext(), string);
                                                            smartRouteBuildRoute.withParam(bundle);
                                                            C0IIG.LIZIZ(str6, str7, string, smartRouteBuildRoute, null);
                                                        }
                                                        if (SetsKt__SetsKt.setOf((Object[]) new MobType[]{MobType.HISTORY_IC_CLICK, MobType.DOWNLOAD_IC_CLICK, MobType.FAVORITE_IC_CLICK}).contains(actionHandler.LJI)) {
                                                            C10CF.LJFF(mPageKey, mFromPage, actionHandler.LJI.getEventName());
                                                        }
                                                        if (actionHandler.LJI == MobType.VIEW_ALL_CLICK) {
                                                            C10CF.LJI(mPageKey, mFromPage, mSectionName);
                                                        }
                                                        if (SetsKt__SetsKt.setOf((Object[]) new MobType[]{MobType.MORE_CLICK, MobType.AWEME_MORE_CLICK}).contains(actionHandler.LJI)) {
                                                            C10CF.LJ(mPageKey, mFromPage, mSectionName, actionHandler.LJI.getEventName());
                                                        }
                                                    }
                                                    try {
                                                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                                            String strLIZ2 = v2.LIZ();
                                                            StringBuilder sb2 = new StringBuilder();
                                                            sb2.append(System.currentTimeMillis());
                                                            sb2.append(",2,");
                                                            sb2.append(c10a6.toString());
                                                            sb2.append(',');
                                                            if (view != null) {
                                                                simpleName = view.getClass().getSimpleName();
                                                            }
                                                            sb2.append(simpleName);
                                                            sb2.append(',');
                                                            sb2.append(strLIZ2);
                                                            C0XNL.LIZJ.LIZ(sb2.toString());
                                                        }
                                                    } catch (Exception e) {
                                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.cin.dat.he.ActionHandler$handleAction$3", "com_ss_android_ugc_aweme_pad_impl_channel_cinema_data_header_ActionHandler$handleAction$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                                    }
                                                }
                                            });
                                        }
                                    } else if (actionHandler.LJI == MobType.REFRESH_CLICK) {
                                        DuxButton duxButton = actionHandler.LIZLLL;
                                        if (duxButton != null) {
                                            duxButton.setVisibility(8);
                                        }
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLIZ, new View.OnClickListener() { // from class: X.10A8
                                            @Override // android.view.View.OnClickListener
                                            public final void onClick(View view) {
                                                ViewEventTracker.onViewClick(view);
                                                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                                    LIZ(this, view);
                                                } else {
                                                    OperateMonitor.onClick(view, C10A8.class.getName());
                                                    LIZ(this, view);
                                                }
                                            }

                                            public static void LIZ(C10A8 c10a8, View view) {
                                                String simpleName;
                                                c10a8.getClass();
                                                if (!NoDoubleClickUtils.isDoubleClick(view)) {
                                                    C10CF.LJ(mPageKey, mFromPage, mSectionName, actionHandler.LJI.getEventName());
                                                    ActionHandler actionHandler2 = actionHandler;
                                                    DuxImageView duxImageView = actionHandler2.LIZ;
                                                    if (duxImageView != null) {
                                                        duxImageView.setVisibility(4);
                                                    }
                                                    DuxImageView duxImageView2 = actionHandler2.LIZIZ;
                                                    if (duxImageView2 != null) {
                                                        duxImageView2.setVisibility(4);
                                                    }
                                                    DuxTextView duxTextView = actionHandler2.LIZJ;
                                                    if (duxTextView != null) {
                                                        duxTextView.setVisibility(4);
                                                    }
                                                    DuxButton duxButton2 = actionHandler2.LIZLLL;
                                                    if (duxButton2 != null) {
                                                        duxButton2.setVisibility(0);
                                                        RotatingDrawable rotatingDrawable = new RotatingDrawable(ContextCompat.getDrawable(duxButton2.getContext(), R.drawable.__res_0x7f0816c3));
                                                        rotatingDrawable.start();
                                                        duxButton2.setIcon(rotatingDrawable);
                                                    }
                                                    actionHandler2.LJIIIIZZ.postDelayed(actionHandler2.LJIIIZ, PageSessionHandleDelay.DEFAULT);
                                                    Function1<String, Unit> function12 = function1;
                                                    if (function12 != null) {
                                                        function12.invoke(str);
                                                    }
                                                }
                                                try {
                                                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                                        String strLIZ2 = v2.LIZ();
                                                        StringBuilder sb2 = new StringBuilder();
                                                        sb2.append(System.currentTimeMillis());
                                                        sb2.append(",2,");
                                                        sb2.append(c10a8.toString());
                                                        sb2.append(',');
                                                        if (view == null) {
                                                            simpleName = null;
                                                        } else {
                                                            simpleName = view.getClass().getSimpleName();
                                                        }
                                                        sb2.append(simpleName);
                                                        sb2.append(',');
                                                        sb2.append(strLIZ2);
                                                        C0XNL.LIZJ.LIZ(sb2.toString());
                                                    }
                                                } catch (Exception e) {
                                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.cin.dat.he.ActionHandler$handleAction$2$1", "com_ss_android_ugc_aweme_pad_impl_channel_cinema_data_header_ActionHandler$handleAction$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                                }
                                            }
                                        });
                                    }
                                } else {
                                    DuxButton duxButton2 = actionHandler.LIZLLL;
                                    if (duxButton2 != null) {
                                        duxButton2.setVisibility(8);
                                    }
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLIZ, new View.OnClickListener() { // from class: X.108F
                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            ViewEventTracker.onViewClick(view);
                                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                                LIZ(this, view);
                                            } else {
                                                OperateMonitor.onClick(view, C108F.class.getName());
                                                LIZ(this, view);
                                            }
                                        }

                                        public static void LIZ(C108F c108f, View view) {
                                            PadVideoAppointmentRepository padVideoAppointmentRepository2 = padVideoAppointmentRepository;
                                            if (padVideoAppointmentRepository2 != null) {
                                                padVideoAppointmentRepository2.LJII(arrayList);
                                            }
                                            String simpleName = null;
                                            if (!NoDoubleClickUtils.isDoubleClick(viewLIZ)) {
                                                boolean zIsLogin = AccountProxyService.userService().isLogin();
                                                StringBuilder sb2 = StringBuilderCache.get();
                                                sb2.append("click appointment all, isLogin: ");
                                                sb2.append(zIsLogin);
                                                C109X.LIZLLL("ActionHandler", StringBuilderCache.release(sb2));
                                                C192402108v.LIZJ(mSectionName);
                                                if (!zIsLogin) {
                                                    Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                                                    final ActionHandler actionHandler2 = actionHandler;
                                                    final PadVideoAppointmentRepository padVideoAppointmentRepository3 = padVideoAppointmentRepository;
                                                    final RecyclerView recyclerView = overScrollRecyclerView;
                                                    final ArrayList<C19244810Ap> arrayList3 = arrayList;
                                                    AccountProxyService.showLogin(currentActivity, "pad_cinema_new_year_show", "click", null, new AccountProxyService.OnLoginCallback() { // from class: X.108G
                                                        @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                                                        public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                                                            AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                                                        }

                                                        @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                                                        public final void onResultOK() {
                                                            actionHandler2.LIZ(padVideoAppointmentRepository3, recyclerView, arrayList3);
                                                        }
                                                    });
                                                } else {
                                                    actionHandler.LIZ(padVideoAppointmentRepository, overScrollRecyclerView, arrayList);
                                                }
                                            }
                                            try {
                                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                                    String strLIZ2 = v2.LIZ();
                                                    StringBuilder sb3 = new StringBuilder();
                                                    sb3.append(System.currentTimeMillis());
                                                    sb3.append(",2,");
                                                    sb3.append(c108f.toString());
                                                    sb3.append(',');
                                                    if (view != null) {
                                                        simpleName = view.getClass().getSimpleName();
                                                    }
                                                    sb3.append(simpleName);
                                                    sb3.append(',');
                                                    sb3.append(strLIZ2);
                                                    C0XNL.LIZJ.LIZ(sb3.toString());
                                                }
                                            } catch (Exception e) {
                                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.cin.dat.he.ActionHandler$handleAction$1", "com_ss_android_ugc_aweme_pad_impl_channel_cinema_data_header_ActionHandler$handleAction$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                            }
                                        }
                                    });
                                }
                            }
                        }
                    }
                    parentView.addView(viewLIZ);
                }
            }
            i2 = 1;
        } else {
            i2 = 1;
        }
        int childCount = parentView.getChildCount();
        if (childCount > i2) {
            int i5 = 0;
            do {
                if (i5 != childCount - 1 && this.LJI != null) {
                    ViewExtKt.LIZJ(this.LJI.intValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(parentView, i5));
                }
                i5++;
            } while (i5 < childCount);
        }
        return map;
    }
}
