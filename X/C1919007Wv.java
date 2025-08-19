package X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.widget.LiveFragmentStatePagerAdapter;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.tabs.TabLayout;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.07Wv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1919007Wv extends LiveFragmentStatePagerAdapter {
    public final Context d;
    public final List<C07X1> e;
    public final Function0<Unit> f;
    public final Map<Integer, InterfaceC1918907Wu> g;
    public HybridCard h;
    public final Map<Integer, Widget> i;
    public C09V6 j;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.e.size();
    }

    public final String LJJI(int i) {
        String strUa;
        InterfaceC1918907Wu interfaceC1918907Wu = (InterfaceC1918907Wu) ((LinkedHashMap) this.g).get(Integer.valueOf(i));
        if (interfaceC1918907Wu == null || (strUa = interfaceC1918907Wu.Ua()) == null) {
            return "";
        }
        return strUa;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.widget.LiveFragmentStatePagerAdapter
    public final Fragment getItem(int i) throws IllegalAccessException, InstantiationException {
        HybridCard hybridCard;
        C1919207Wx c1919207Wx;
        String str;
        Widget widget;
        if (i >= 0 && i < this.e.size()) {
            C07X1 c07x1 = this.e.get(i);
            String str2 = "";
            String str3 = null;
            if (c07x1 instanceof C07X0) {
                Pair[] pairArr = new Pair[2];
                C09V6 c09v6 = this.j;
                if (c09v6 != null) {
                    str = c09v6.b;
                } else {
                    str = null;
                }
                pairArr[0] = TuplesKt.to("tab_key", str);
                C09V6 c09v62 = this.j;
                if (c09v62 != null) {
                    str3 = c09v62.c;
                }
                pairArr[1] = TuplesKt.to(MiPushMessage.KEY_CONTENT, str3);
                Map map = MapsKt__MapsKt.mutableMapOf(pairArr);
                if (((LinkedHashMap) this.i).get(Integer.valueOf(i)) != null) {
                    widget = (Widget) ((LinkedHashMap) this.i).get(Integer.valueOf(i));
                } else {
                    widget = ((C07X0) c07x1).LIZLLL.newInstance();
                }
                String str4 = c07x1.LIZ;
                if (str4 != null) {
                    str2 = str4;
                }
                Intrinsics.checkNotNull(widget);
                Intrinsics.checkNotNullParameter(widget, "widget");
                Intrinsics.checkNotNullParameter(map, "map");
                C07X4 c07x4 = new C07X4(widget, map);
                c07x4.f = str2;
                c1919207Wx = c07x4;
            } else if (c07x1 instanceof C1919407Wz) {
                if (this.h == null) {
                    C1919407Wz c1919407Wz = (C1919407Wz) c07x1;
                    String str5 = c1919407Wz.LIZLLL;
                    if (str5 != null && str5.length() != 0) {
                        IBaseBrowserService iBaseBrowserService = (IBaseBrowserService) ServiceManager.LJIIJ(IBaseBrowserService.class);
                        Context context = this.d;
                        Uri uri = Uri.parse(str5);
                        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                        hybridCard = iBaseBrowserService.getHybridCard(context, uri, new CommonLifecycle() { // from class: X.07Wy
                            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                            public final void onLoadSuccess(View view) {
                                super.onLoadSuccess(view);
                                this.LIZ.f.invoke();
                            }
                        }, Bundle.EMPTY);
                    } else {
                        hybridCard = null;
                    }
                    this.h = hybridCard;
                    if (hybridCard != null) {
                        hybridCard.load(null, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("container_payload", c1919407Wz.LJ)));
                    }
                }
                if (this.h == null) {
                    new C1919207Wx();
                }
                String str6 = c07x1.LIZ;
                if (str6 != null) {
                    str2 = str6;
                }
                HybridCard cachedHybridCard = this.h;
                Intrinsics.checkNotNull(cachedHybridCard);
                int size = this.e.size();
                Intrinsics.checkNotNullParameter(cachedHybridCard, "cachedHybridCard");
                C1919107Ww c1919107Ww = new C1919107Ww(cachedHybridCard);
                c1919107Ww.e = str2;
                c1919107Ww.h = size;
                c1919207Wx = c1919107Ww;
            } else {
                c1919207Wx = new C1919207Wx();
            }
            this.g.put(Integer.valueOf(i), c1919207Wx);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("当前创建了item的序号是 ");
            sb.append(i);
            C1918807Wt.LIZ(StringBuilderCache.release(sb));
            return c1919207Wx;
        }
        C1919207Wx c1919207Wx2 = new C1919207Wx();
        this.g.put(Integer.valueOf(i), c1919207Wx2);
        return c1919207Wx2;
    }

    public final void LJJIFFI(TabLayout.Tab tab, String tabSelectedFrom, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(tabSelectedFrom, "tabSelectedFrom");
        C1918807Wt.LIZ("Adapter.onTabSelected");
        InterfaceC1918907Wu interfaceC1918907Wu = (InterfaceC1918907Wu) ((LinkedHashMap) this.g).get(Integer.valueOf(tab.getPosition()));
        if (interfaceC1918907Wu != null) {
            interfaceC1918907Wu.onTabSelected();
            String tabKey = interfaceC1918907Wu.Ua();
            String tabType = String.valueOf(interfaceC1918907Wu.getType());
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("enter_from_type", tabSelectedFrom);
            Intrinsics.checkNotNullParameter(tabKey, "tabKey");
            Intrinsics.checkNotNullParameter(tabType, "tabType");
            C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_STATUS_PANEL_SELECT, null, null, null);
            jSONObject.put("tab_key", tabKey);
            jSONObject.put("tab_type", tabType);
            c944660aa5LIZJ.LJ = jSONObject;
            c944660aa5LIZJ.LJFF = true;
            c944660aa5LIZJ.getClass();
            c944660aa5LIZJ.LIZJ(tabKey);
            c944660aa5LIZJ.LIZ().LIZ();
            if (z) {
                C1918807Wt.LIZ("cachedItems.onTabSelected");
                C1918807Wt.LIZIZ(interfaceC1918907Wu.Ua(), String.valueOf(interfaceC1918907Wu.getType()), tabSelectedFrom);
            }
        }
    }

    public final void LJJII(int i, long j, String enterFromType) {
        Intrinsics.checkNotNullParameter(enterFromType, "enterFromType");
        InterfaceC1918907Wu interfaceC1918907Wu = (InterfaceC1918907Wu) ((LinkedHashMap) this.g).get(Integer.valueOf(i));
        if (interfaceC1918907Wu != null) {
            String curShownTabKey = interfaceC1918907Wu.Ua();
            Intrinsics.checkNotNullParameter(curShownTabKey, "curShownTabKey");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("duration", String.valueOf((System.currentTimeMillis() / 1000) - j));
            linkedHashMap.put("tab_key", curShownTabKey);
            linkedHashMap.put("enter_from_type", enterFromType);
            C2359291HGy.LIZLLL().sendLog("livesdk_anchor_status_panel_tab_show_duration", linkedHashMap, new C274780Aj3(), Room.class);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1919007Wv(FragmentManager fm, Context context, List dataList, Function0 onAnnieLoadSuccess) {
        super(fm);
        Intrinsics.checkNotNullParameter(fm, "fm");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Intrinsics.checkNotNullParameter(onAnnieLoadSuccess, "onAnnieLoadSuccess");
        this.d = context;
        this.e = dataList;
        this.f = onAnnieLoadSuccess;
        this.g = new LinkedHashMap();
        this.i = new LinkedHashMap();
    }
}
