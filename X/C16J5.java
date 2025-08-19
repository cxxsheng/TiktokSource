package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16J5, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16J5 extends PopupWindow {
    public final Context LIZ;
    public final RecyclerView LIZIZ;
    public final RecyclerView LIZJ;
    public C2151108Oc LIZLLL;
    public C2151108Oc LJ;
    public C16JC LJFF;
    public int LJI;
    public int LJII;

    public final void LIZIZ(List<C16J4> list) {
        C2151108Oc c2151108Oc = this.LIZLLL;
        if (c2151108Oc == null) {
            final C2151108Oc c2151108Oc2 = new C2151108Oc();
            c2151108Oc2.setData(list);
            c2151108Oc2.b = new InterfaceC2151208Od() { // from class: X.16J6
                @Override // X.InterfaceC2151208Od
                public final boolean LIZ(View target, C16J4 item) {
                    C16J4 c16j4;
                    Intrinsics.checkNotNullParameter(target, "target");
                    Intrinsics.checkNotNullParameter(item, "item");
                    C16J5 c16j5 = this.LIZ;
                    C16JC c16jc = c16j5.LJFF;
                    if (c16jc == null) {
                        return false;
                    }
                    C2151108Oc c2151108Oc3 = c16j5.LJ;
                    if (c2151108Oc3 != null) {
                        c16j4 = c2151108Oc3.c;
                    } else {
                        c16j4 = null;
                    }
                    return c16jc.LIZ(0, target, item, c16j4);
                }

                @Override // X.InterfaceC2151208Od
                public final void LIZIZ(View target, C16J4 item) {
                    C16J4 c16j4;
                    Intrinsics.checkNotNullParameter(target, "target");
                    Intrinsics.checkNotNullParameter(item, "item");
                    C16J5 c16j5 = this.LIZ;
                    if (c16j5.LJI == 1) {
                        c2151108Oc2.notifyDataSetChanged();
                        this.LIZ.LIZJ(item.LIZJ());
                        return;
                    }
                    C16JC c16jc = c16j5.LJFF;
                    if (c16jc == null) {
                        return;
                    }
                    C2151108Oc c2151108Oc3 = c16j5.LJ;
                    if (c2151108Oc3 != null) {
                        c16j4 = c2151108Oc3.c;
                    } else {
                        c16j4 = null;
                    }
                    c16jc.LIZIZ(item, c16j4);
                }
            };
            this.LIZLLL = c2151108Oc2;
            this.LIZIZ.setAdapter(c2151108Oc2);
            this.LIZIZ.setLayoutManager(new LinearLayoutManager(this.LIZ));
            return;
        }
        c2151108Oc.setData(list);
        c2151108Oc.notifyDataSetChanged();
        this.LIZIZ.scrollToPosition(0);
    }

    public final void LIZJ(List<C16J4> list) {
        C2151108Oc c2151108Oc = this.LJ;
        if (c2151108Oc == null) {
            C2151108Oc c2151108Oc2 = new C2151108Oc();
            c2151108Oc2.setData(list);
            c2151108Oc2.b = new InterfaceC2151208Od() { // from class: X.16J7
                @Override // X.InterfaceC2151208Od
                public final boolean LIZ(View target, C16J4 item) {
                    C16J4 c16j4;
                    Intrinsics.checkNotNullParameter(target, "target");
                    Intrinsics.checkNotNullParameter(item, "item");
                    C16J5 c16j5 = this.LIZ;
                    C16JC c16jc = c16j5.LJFF;
                    if (c16jc != null) {
                        C2151108Oc c2151108Oc3 = c16j5.LIZLLL;
                        if (c2151108Oc3 != null) {
                            c16j4 = c2151108Oc3.c;
                        } else {
                            c16j4 = null;
                        }
                        return c16jc.LIZ(1, target, c16j4, item);
                    }
                    return false;
                }

                @Override // X.InterfaceC2151208Od
                public final void LIZIZ(View target, C16J4 item) {
                    C16J4 c16j4;
                    Intrinsics.checkNotNullParameter(target, "target");
                    Intrinsics.checkNotNullParameter(item, "item");
                    C16J5 c16j5 = this.LIZ;
                    C16JC c16jc = c16j5.LJFF;
                    if (c16jc != null) {
                        C2151108Oc c2151108Oc3 = c16j5.LIZLLL;
                        if (c2151108Oc3 != null) {
                            c16j4 = c2151108Oc3.c;
                        } else {
                            c16j4 = null;
                        }
                        c16jc.LIZIZ(c16j4, item);
                    }
                }
            };
            this.LJ = c2151108Oc2;
            this.LIZJ.setAdapter(c2151108Oc2);
            this.LIZJ.setLayoutManager(new LinearLayoutManager(this.LIZ));
            return;
        }
        c2151108Oc.setData(list);
        c2151108Oc.notifyDataSetChanged();
        this.LIZJ.scrollToPosition(0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C16J5(Context context) {
        super(LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2966, (ViewGroup) null));
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.tus);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LIZIZ = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.tuu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LIZJ = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.tur), "findViewById(...)");
        this.LJII = -1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getContentView(), new ACListenerS40S0100000_2(this, 4619));
        setAnimationStyle(R.style.__res_0x7f120a00);
        setWidth(-1);
        setHeight(-2);
        setFocusable(false);
        setOutsideTouchable(false);
    }

    public final void LIZ(int i, C16J2 data, int i2) {
        List<C16J4> arrayList;
        Intrinsics.checkNotNullParameter(data, "data");
        this.LJI = i2;
        this.LJII = i;
        if (i2 == 1) {
            this.LIZIZ.getLayoutParams().width = UIUtils.getScreenWidth(this.LIZ) / 2;
            this.LIZJ.getLayoutParams().width = UIUtils.getScreenWidth(this.LIZ) / 2;
            this.LIZJ.setVisibility(0);
            LIZIZ(data.LIZJ());
            List<C16J4> listLIZJ = data.LIZJ();
            if (listLIZJ == null) {
                listLIZJ = new ArrayList<>();
            }
            Iterator<C16J4> it = listLIZJ.iterator();
            while (true) {
                if (it.hasNext()) {
                    C16J4 next = it.next();
                    Integer numLJFF = next.LJFF();
                    if (numLJFF != null && numLJFF.intValue() == 1) {
                        arrayList = next.LIZJ();
                        if (arrayList == null) {
                            arrayList = new ArrayList<>();
                        }
                    }
                } else {
                    arrayList = new ArrayList<>();
                    break;
                }
            }
            LIZJ(arrayList);
        } else {
            this.LIZIZ.getLayoutParams().width = -1;
            this.LIZJ.getLayoutParams().width = 0;
            this.LIZJ.setVisibility(4);
            LIZIZ(data.LIZJ());
            LIZJ(new ArrayList());
        }
        this.LIZIZ.requestLayout();
    }
}
