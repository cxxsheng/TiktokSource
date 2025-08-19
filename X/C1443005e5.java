package X;

import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xr.business.helper.feedsharehelper.XrFeedShareDebugInfoType;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.05e5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1443005e5 extends LinearLayout {
    public final String a;
    public final RecyclerView b;
    public final List<Pair<XrFeedShareDebugInfoType, AppCompatTextView>> c;
    public final C1452405fb d;
    public XrRoomInfo e;
    public boolean f;
    public XrFeedShareDebugInfoType g;

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.h.feedsharehelper.XrFeedShareDebugDetailInfoView", "com_bytedance_android_xr_business_helper_feedsharehelper_XrFeedShareDebugDetailInfoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.05fb] */
    public C1443005e5(final Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = "[xr_feed_share_helper] XrFeedShareDebugDetailInfoView";
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.d = new RecyclerView.Adapter<C1452505fc>(context) { // from class: X.05fb
            public final List<C1452605fd> a;

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemCount() {
                return ((ArrayList) this.a).size();
            }

            {
                Intrinsics.checkNotNullParameter(context, "context");
                this.a = new ArrayList();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                return new C1452505fc(parent);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                C1452505fc holder = (C1452505fc) viewHolder;
                Intrinsics.checkNotNullParameter(holder, "holder");
                C1452605fd c1452605fd = (C1452605fd) ((ArrayList) this.a).get(i);
                String key = c1452605fd.LIZ;
                String value = c1452605fd.LIZIZ;
                boolean z = c1452605fd.LIZJ;
                XrRoomInfo roomInfo = c1452605fd.LJ;
                holder.getClass();
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(value, "value");
                Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
                holder.b.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(holder.a.getContext().getResources(), R.color.__res_0x7f061b43));
                holder.c.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(holder.a.getContext().getResources(), R.color.__res_0x7f061b43));
                if (z) {
                    C1822360xPj.LJFF(holder.b);
                    C1822360xPj.LJI(holder.c);
                    holder.c.setText(value);
                    return;
                }
                C1822360xPj.LJI(holder.b);
                holder.b.setText(key);
                C1822360xPj.LJI(holder.c);
                holder.c.setText(value);
                if (!StringsKt__StringsKt.contains$default((CharSequence) key, (CharSequence) "received", false, 2, (Object) null)) {
                    return;
                }
                holder.b.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(holder.a.getContext().getResources(), R.color.__res_0x7f06253f));
                holder.c.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(holder.a.getContext().getResources(), R.color.__res_0x7f06253f));
            }
        };
        XrFeedShareDebugInfoType xrFeedShareDebugInfoType = XrFeedShareDebugInfoType.TYPE_SEND_MSG;
        this.g = xrFeedShareDebugInfoType;
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d4525, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nw);
        this.b = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.wlu);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nm);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e63);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS16S0200000_2(this, context, 1285));
        }
        new ArrayAdapter(context, R.layout.__res_0x7f0d4553).addAll(C450301iM.LIZ.getEmail_list());
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 4664));
        }
        arrayList.add(TuplesKt.to(xrFeedShareDebugInfoType, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.xtb)));
        arrayList.add(TuplesKt.to(XrFeedShareDebugInfoType.TYPE_RECEIVE_MSG, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vi5)));
        arrayList.add(TuplesKt.to(XrFeedShareDebugInfoType.TYPE_AID_LIST, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.act)));
        arrayList.add(TuplesKt.to(XrFeedShareDebugInfoType.TYPE_MIX_MSG, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.reu)));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) pair.getSecond(), new ACListenerS16S0200000_2(this, pair, 1286));
        }
    }

    public final void LIZ(XrFeedShareDebugInfoType type, XrRoomInfo xrRoomInfo) {
        Intrinsics.checkNotNullParameter(type, "type");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showDebugInfo type: ");
        sb.append(type);
        C1822560xQ3.LIZLLL(xrRtcLogger, str, StringBuilderCache.release(sb), null, 4);
        setVisibility(0);
        this.e = xrRoomInfo;
        this.g = type;
        if (!this.f) {
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(XQContext.INSTANCE.getContextSecurity());
            RecyclerView recyclerView = this.b;
            if (recyclerView != null) {
                recyclerView.setAdapter(this.d);
            }
            RecyclerView recyclerView2 = this.b;
            if (recyclerView2 != null) {
                recyclerView2.setLayoutManager(linearLayoutManager);
            }
            RecyclerView recyclerView3 = this.b;
            if (recyclerView3 != null) {
                recyclerView3.addItemDecoration(new DividerItemDecoration(getContext(), 1));
            }
            this.f = true;
        }
        Iterator it = ((ArrayList) this.c).iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            Object first = pair.getFirst();
            TextView textView = (TextView) pair.getSecond();
            if (first == type) {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f06253f));
                textView.setTypeface(Typeface.defaultFromStyle(1));
            } else {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f060601));
                textView.setTypeface(Typeface.defaultFromStyle(0));
            }
        }
        if (xrRoomInfo != null) {
            getClass();
            xrRoomInfo.getClass();
        }
        RecyclerView recyclerView4 = this.b;
        if (recyclerView4 != null) {
            recyclerView4.scrollToPosition(getItemCount() - 1);
        }
    }
}
