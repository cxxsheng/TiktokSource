package com.bytedance.android.livesdk.ktvimpl.ktvcomponent.ui.audience;

import X.AbstractC1443570nYm;
import X.AbstractC650090PVc;
import X.AbstractC650250PVs;
import X.C0C5T;
import X.C0C62;
import X.C0CCE;
import X.C0PV8;
import X.C0PV9;
import X.C0PVZ;
import X.C0PWP;
import X.C0PWW;
import X.C0PWZ;
import X.C1621630sBy;
import X.C1927107Zy;
import X.C268680AYd;
import X.C269530Aaa;
import X.C269790Ab0;
import X.C269830Ab4;
import X.C270860Acj;
import X.C271010Acy;
import X.C271100Ad7;
import X.C271180AdF;
import X.C307620Buv;
import X.C313670CBe;
import X.C648360POl;
import X.C650330PWa;
import X.C650350PWc;
import X.C668970Q5s;
import X.C909610ZfY;
import X.InterfaceC1162704Zy;
import X.InterfaceC1702406ep;
import X.InterfaceC271390Ada;
import X.InterfaceC312270C5u;
import X.InterfaceC655010Pfs;
import Y.AConsumerS102S0100000_15;
import Y.AObjectS153S0100000_15;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.core.utils.kt.DataContextExtensionKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.ktv.common.karaokestation.model.FirstLevelTab;
import com.bytedance.android.live.ktv.common.karaokestation.model.UpdateTabType;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.multilink.ktv.SongUniqueInfo;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.KtvComponentOrderSongDataContext;
import com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS357S0000000_5;
import kotlin.jvm.internal.ALambdaS488S0200000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class AudienceKtvComponentStrategy implements C0PWZ, Observer<KVData> {
    public C650350PWc a;
    public C0PWW b;
    public ViewGroup c;
    public View d;
    public HSImageView e;
    public TextView f;
    public TextView g;
    public TextView h;
    public TextView i;
    public View j;
    public final CompositeDisposable k = new CompositeDisposable();
    public LiveWidget l;

    /* renamed from: m, reason: collision with root package name */
    public String f6725m;
    public boolean n;
    public boolean o;
    public Integer p;
    public Integer q;
    public boolean r;
    public long s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f6726t;
    public int u;
    public Function1<? super Long, Unit> v;

    @Override // X.C0PWZ
    public final void LIZJ() {
    }

    @Override // X.C0PWZ
    public final void LJ() {
    }

    @Override // X.C0PWZ
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3d81;
    }

    @Override // X.C0PWZ
    public final Context getContext() {
        LiveWidget liveWidget = this.l;
        if (liveWidget != null) {
            return liveWidget.context;
        }
        return null;
    }

    @Override // X.C0PWZ
    public final DataCenter getDataCenter() {
        LiveWidget liveWidget = this.l;
        if (liveWidget != null) {
            return liveWidget.dataCenter;
        }
        return null;
    }

    @Override // X.C0PWZ
    public final void LIZ() {
        Integer value;
        NextLiveData<Integer> nextLiveData;
        String strLIZIZ = C269830Ab4.LIZIZ();
        boolean z = this.n;
        C0PWW c0pww = this.b;
        if (c0pww != null && (nextLiveData = c0pww.j) != null) {
            value = nextLiveData.getValue();
        } else {
            value = null;
        }
        C271180AdF.LIZLLL(strLIZIZ, z, null, value, 8);
    }

    @Override // X.C0PWZ
    public final void LJI() {
        if (this.n) {
            C269830Ab4.LJFF();
        }
        this.n = false;
        TextView textView = this.f;
        if (textView != null) {
            textView.setVisibility(8);
        }
        TextView textView2 = this.g;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
    }

    public final void LJIILIIL() {
        int iIntValue;
        LiveWidget liveWidget;
        DataCenter dataCenter;
        NextLiveData<Integer> nextLiveData;
        Integer value;
        C0PV9.LIZ.getClass();
        if (C0PV9.LJIIIIZZ()) {
            return;
        }
        KtvContext.L1.getClass();
        if (C0PWP.LJII()) {
            View view = this.j;
            if (view != null) {
                view.setVisibility(0);
            }
            TextView textView = this.i;
            if (textView != null) {
                textView.setVisibility(8);
            }
            TextView textView2 = this.h;
            if (textView2 != null) {
                textView2.setVisibility(8);
                return;
            }
            return;
        }
        View view2 = this.j;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        C0PWW c0pww = this.b;
        if (c0pww != null && (nextLiveData = c0pww.j) != null && (value = nextLiveData.getValue()) != null) {
            iIntValue = value.intValue();
            if (iIntValue != 0) {
                TextView textView3 = this.i;
                if (textView3 != null) {
                    textView3.setText(String.valueOf(iIntValue));
                }
                TextView textView4 = this.h;
                if (textView4 != null) {
                    textView4.setText(String.valueOf(iIntValue));
                }
                TextView textView5 = this.i;
                if (textView5 != null) {
                    textView5.setVisibility(0);
                }
                TextView textView6 = this.h;
                if (textView6 != null) {
                    textView6.setVisibility(0);
                }
            }
            liveWidget = this.l;
            if (liveWidget == null && (dataCenter = liveWidget.dataCenter) != null) {
                dataCenter.lambda$put$1("data_ksong_unread_count", Integer.valueOf(iIntValue));
                return;
            }
        }
        iIntValue = 0;
        TextView textView7 = this.i;
        if (textView7 != null) {
            textView7.setVisibility(8);
        }
        TextView textView8 = this.h;
        if (textView8 != null) {
            textView8.setVisibility(8);
        }
        liveWidget = this.l;
        if (liveWidget == null) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0060  */
    @Override // X.C0PWZ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDestroy() {
        /*
            r6 = this;
            java.lang.Class<com.bytedance.android.live.liveinteract.api.IInteractService> r0 = com.bytedance.android.live.liveinteract.api.IInteractService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.live.liveinteract.api.IInteractService r0 = (com.bytedance.android.live.liveinteract.api.IInteractService) r0
            int r0 = r0.getCurrentScene()
            r1 = 1
            if (r0 != 0) goto Lbf
            X.0C7H r0 = X.C0C7H.LJIIJ()
            T r0 = r0.LIZIZ
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L1f
            int r0 = r0.intValue()
            if (r0 == 0) goto Lbf
        L1f:
            r5 = 1
        L20:
            int r0 = X.C648360POl.g
            X.0POl r0 = X.C269790Ab0.LIZ()
            r4 = 0
            if (r0 == 0) goto L5e
            java.util.List r0 = r0.hl1()
            if (r0 == 0) goto L5e
            java.util.Iterator r3 = r0.iterator()
        L33:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L5e
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.bytedance.android.live.multilink.ktv.SongUniqueInfo r0 = (com.bytedance.android.live.multilink.ktv.SongUniqueInfo) r0
            boolean r0 = r0.isPublic()
            r0 = r0 ^ 1
            if (r0 == 0) goto L33
            if (r2 == 0) goto L5e
            kotlin.properties.ReadOnlyProperty r3 = X.C668970Q5s.U
            kotlin.reflect.KProperty<java.lang.Object>[] r2 = X.C668970Q5s.LIZ
            r0 = 279(0x117, float:3.91E-43)
            r0 = r2[r0]
            java.lang.Object r0 = r3.getValue(r4, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L60
        L5e:
            if (r5 == 0) goto L7c
        L60:
            X.0PWP r0 = com.bytedance.android.livesdk.ktvimpl.base.KtvContext.L1
            r0.getClass()
            com.bytedance.android.livesdk.ktvimpl.base.KtvContext r0 = X.C0PWP.LJI()
            if (r0 == 0) goto L7c
            X.04Zt r0 = r0.ul1()
            if (r0 == 0) goto L7c
            java.lang.Object r0 = r0.getValue()
            X.0Abk r0 = (X.InterfaceC270250Abk) r0
            if (r0 == 0) goto L7c
            r0.pb(r4)
        L7c:
            X.0AdD r0 = X.C298690BgW.f
            r0.getClass()
            boolean r0 = X.C271160AdD.LIZLLL()
            if (r0 == 0) goto Lae
            X.0C7H r0 = X.C0C7H.LJIIJ()
            T r0 = r0.LIZIZ
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto Lae
            int r0 = r0.intValue()
            if (r0 != r1) goto Lae
            X.0BgW r0 = X.C271160AdD.LIZ()
            if (r0 == 0) goto Lae
            X.06ep r0 = r0.Zk1()
            if (r0 == 0) goto Lae
            java.lang.Object r0 = r0.getValue()
            X.0AdC r0 = (X.InterfaceC271150AdC) r0
            if (r0 == 0) goto Lae
            r0.ub()
        Lae:
            com.bytedance.android.live.core.tetris.widgets.LiveWidget r0 = r6.l
            if (r0 == 0) goto Lb9
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r0.dataCenter
            if (r0 == 0) goto Lb9
            r0.removeObserver(r6)
        Lb9:
            io.reactivex.disposables.CompositeDisposable r0 = r6.k
            r0.dispose()
            return
        Lbf:
            r5 = 0
            goto L20
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.ktvcomponent.ui.audience.AudienceKtvComponentStrategy.onDestroy():void");
    }

    public final void LJIILL() {
        List<Pair<Long, String>> arrayList;
        NextLiveData<Integer> nextLiveData;
        NextLiveData<Integer> nextLiveData2;
        NextLiveData<Integer> nextLiveData3;
        Integer value;
        MutableLiveData<C271010Acy> mutableLiveDataFe1;
        C271010Acy value2;
        int value3;
        boolean z;
        String str;
        C270860Acj c270860AcjTj;
        Pair<Integer, UpdateTabType> pairGX;
        ArrayList arrayList2 = new ArrayList();
        KtvComponentOrderSongDataContext.f.getClass();
        InterfaceC655010Pfs interfaceC655010PfsLIZ = KtvComponentOrderSongDataContext.Companion.LIZ();
        if (interfaceC655010PfsLIZ != null && (mutableLiveDataFe1 = interfaceC655010PfsLIZ.fe1()) != null && (value2 = mutableLiveDataFe1.getValue()) != null && value2.LJIIIZ) {
            InterfaceC271390Ada interfaceC271390AdaLIZIZ = KtvComponentOrderSongDataContext.Companion.LIZIZ();
            if (interfaceC271390AdaLIZIZ != null && (pairGX = interfaceC271390AdaLIZIZ.GX()) != null) {
                value3 = pairGX.getFirst().intValue();
            } else {
                value3 = FirstLevelTab.Unknown.getValue();
            }
            FirstLevelTab firstLevelTab = FirstLevelTab.OrderedSongTab;
            if (value3 == firstLevelTab.getValue()) {
                z = true;
            } else {
                z = false;
            }
            InterfaceC271390Ada interfaceC271390AdaLIZIZ2 = KtvComponentOrderSongDataContext.Companion.LIZIZ();
            if (interfaceC271390AdaLIZIZ2 != null && (c270860AcjTj = interfaceC271390AdaLIZIZ2.Tj(firstLevelTab.getValue())) != null) {
                str = c270860AcjTj.LIZ;
            } else {
                str = null;
            }
            boolean zAreEqual = Intrinsics.areEqual(str, "play_list");
            if (z && zAreEqual) {
                C269830Ab4.LIZ(false);
                return;
            }
        }
        C0PWW c0pww = this.b;
        if (c0pww == null || (arrayList = c0pww.i) == null) {
            arrayList = new ArrayList<>();
        }
        int i = C648360POl.g;
        C648360POl c648360POlLIZ = C269790Ab0.LIZ();
        if (c648360POlLIZ != null) {
            Iterator it = ((ArrayList) c648360POlLIZ.dl1()).iterator();
            while (it.hasNext()) {
                SongUniqueInfo songUniqueInfo = (SongUniqueInfo) it.next();
                arrayList2.add(new Pair(Long.valueOf(songUniqueInfo.getSongId()), songUniqueInfo.getUserId()));
            }
        }
        Iterator<Pair<Long, String>> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            if (!arrayList2.contains(it2.next())) {
                it2.remove();
            }
        }
        C0PWW c0pww2 = this.b;
        if (c0pww2 != null) {
            c0pww2.i = arrayList;
        }
        int size = arrayList2.size() - arrayList.size();
        C0PWW c0pww3 = this.b;
        if (c0pww3 == null || (nextLiveData3 = c0pww3.j) == null || (value = nextLiveData3.getValue()) == null || value.intValue() == 0 ? size != 0 : size == 0) {
            C0PWW c0pww4 = this.b;
            if (c0pww4 != null && (nextLiveData2 = c0pww4.j) != null) {
                nextLiveData2.setValue(Integer.valueOf(size));
            }
            C269830Ab4.LJFF();
        }
        C0PWW c0pww5 = this.b;
        if (c0pww5 != null && (nextLiveData = c0pww5.j) != null) {
            nextLiveData.setValue(Integer.valueOf(size));
        }
    }

    @Override // X.C0PWZ
    public final void LJFF(Function1<? super Long, Unit> function1) {
        this.v = function1;
    }

    @Override // X.C0PWZ
    public final void LJIIJ(C909610ZfY<? extends C0PVZ, ? extends AbstractC650090PVc, ? extends AbstractC650250PVs> valid) {
        HSImageView hSImageView;
        Intrinsics.checkNotNullParameter(valid, "valid");
        C650350PWc c650350PWc = this.a;
        if (c650350PWc != null && (hSImageView = c650350PWc.LJIIIZ) != null) {
            hSImageView.setVisibility(8);
        }
        this.o = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0PWZ
    public final void LIZIZ(C909610ZfY<? extends C0PVZ, ? extends AbstractC650090PVc, ? extends AbstractC650250PVs> valid) {
        String strLJI;
        HSImageView hSImageView;
        Intrinsics.checkNotNullParameter(valid, "valid");
        C650350PWc c650350PWc = this.a;
        if (c650350PWc != null && (hSImageView = c650350PWc.LJIIIZ) != null) {
            hSImageView.setVisibility(0);
        }
        C0PV8 c0pv8LIZJ = ((C0PVZ) valid.LIZJ).LIZJ();
        if (c0pv8LIZJ != null) {
            strLJI = c0pv8LIZJ.LJI();
        } else {
            strLJI = null;
        }
        LJIILJJIL(strLJI);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0PWZ
    public final void LJII(C909610ZfY<? extends C0PVZ, ? extends AbstractC650090PVc, ? extends AbstractC650250PVs> valid) {
        String coverUrl;
        KtvMusic music;
        C650350PWc c650350PWc;
        HSImageView hSImageView;
        Intrinsics.checkNotNullParameter(valid, "valid");
        this.o = true;
        if (C271100Ad7.LIZ(valid) && (c650350PWc = this.a) != null && (hSImageView = c650350PWc.LJIIIZ) != null) {
            hSImageView.setVisibility(0);
        }
        MusicPanel musicPanelLIZIZ = ((C0PVZ) valid.LIZJ).LIZIZ();
        if (musicPanelLIZIZ != null && (music = musicPanelLIZIZ.getMusic()) != null) {
            coverUrl = music.getCoverUrl();
        } else {
            coverUrl = null;
        }
        LJIILJJIL(coverUrl);
    }

    @Override // X.C0PWZ
    public final void LJIIIZ(C909610ZfY<? extends C0PVZ, ? extends AbstractC650090PVc, ? extends AbstractC650250PVs> valid) {
        HSImageView hSImageView;
        Intrinsics.checkNotNullParameter(valid, "valid");
        C650350PWc c650350PWc = this.a;
        if (c650350PWc != null && (hSImageView = c650350PWc.LJIIIZ) != null) {
            hSImageView.setVisibility(8);
        }
        HSImageView hSImageView2 = this.e;
        if (hSImageView2 != null) {
            hSImageView2.setActualImageResource(R.drawable.__res_0x7f086dd9);
        }
        this.f6725m = null;
        this.o = false;
    }

    @Override // X.C0PWZ
    public final void LJIIIIZZ(int i) {
        boolean z = true;
        if (!this.n) {
            this.n = true;
            C269830Ab4.LJFF();
        }
        TextView textView = this.f;
        if (textView != null) {
            textView.setVisibility(0);
        }
        TextView textView2 = this.f;
        if (textView2 != null) {
            textView2.setText(String.valueOf(i));
        }
        ViewGroup viewGroup = this.c;
        if (viewGroup == null || viewGroup.getVisibility() != 0) {
            z = false;
        }
        if (z) {
            if (this.n) {
                TextView textView3 = this.g;
                if (textView3 != null) {
                    textView3.setVisibility(0);
                    return;
                }
                return;
            }
            TextView textView4 = this.g;
            if (textView4 == null) {
                return;
            }
            textView4.setVisibility(8);
            return;
        }
        TextView textView5 = this.g;
        if (textView5 == null) {
            return;
        }
        textView5.setVisibility(8);
    }

    public final void LJIILJJIL(String str) {
        ViewGroup viewGroup = this.c;
        if (viewGroup != null && viewGroup.getVisibility() == 0) {
            if (str != null && Intrinsics.areEqual(str, this.f6725m)) {
                return;
            }
            if (!TextUtils.isEmpty(str)) {
                HSImageView hSImageView = this.e;
                if (hSImageView != null) {
                    LiveImageUtils.LJJ(hSImageView, IImageModel.CC.genBy(str), C1621630sBy.LIZJ(25.0f), C1621630sBy.LIZJ(25.0f), 0);
                    this.f6725m = str;
                    return;
                }
                return;
            }
            HSImageView hSImageView2 = this.e;
            if (hSImageView2 != null) {
                hSImageView2.setActualImageResource(R.drawable.__res_0x7f086dd9);
            }
            this.f6725m = null;
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        Boolean bool;
        LiveWidget liveWidget;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        KVData kVData = (KVData) obj;
        if (kVData != null && (key = kVData.getKey()) != null && key.hashCode() == 1987819643 && key.equals("paid_live_hidden_link_multi_view") && (bool = (Boolean) kVData.getData()) != null) {
            if (bool.booleanValue()) {
                this.u++;
                LiveWidget liveWidget2 = this.l;
                if (liveWidget2 != null && (viewGroup2 = liveWidget2.containerView) != null) {
                    viewGroup2.setVisibility(8);
                    return;
                }
                return;
            }
            this.u--;
            if (this.u > 0 || (liveWidget = this.l) == null || (viewGroup = liveWidget.containerView) == null) {
                return;
            }
            viewGroup.setVisibility(0);
        }
    }

    public final void LJIIJJI(Integer num, Integer num2) {
        String strLJJIIJZLJL;
        boolean z;
        String str;
        InterfaceC1162704Zy<Integer> interfaceC1162704ZyGl1;
        Integer value;
        if (this.r) {
            strLJJIIJZLJL = "new_audience";
        } else {
            strLJJIIJZLJL = KtvLoggerHelper.LJJIIJZLJL(this.p, this.q);
            if (strLJJIIJZLJL == null) {
                strLJJIIJZLJL = "";
            }
        }
        String strLJJIIJZLJL2 = KtvLoggerHelper.LJJIIJZLJL(num, num2);
        if (!Intrinsics.areEqual(strLJJIIJZLJL, strLJJIIJZLJL2)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.s = jCurrentTimeMillis;
            Function1<? super Long, Unit> function1 = this.v;
            if (function1 != null) {
                function1.invoke(Long.valueOf(jCurrentTimeMillis));
            }
            C650330PWa.n.getClass();
            C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
            if (c650330PWaLIZ != null && (interfaceC1162704ZyGl1 = c650330PWaLIZ.gl1()) != null && (value = interfaceC1162704ZyGl1.getValue()) != null && value.intValue() == 2) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                str = "auto";
            } else {
                str = null;
            }
            C271180AdF.LJI(strLJJIIJZLJL2, strLJJIIJZLJL2, str);
            C269830Ab4.LJFF();
        }
    }

    public final void LJIIL(Integer num, Integer num2) {
        boolean z;
        String str;
        InterfaceC1162704Zy<Integer> interfaceC1162704ZyGl1;
        Integer value;
        String strLJJIIJZLJL = KtvLoggerHelper.LJJIIJZLJL(num, num2);
        long jCurrentTimeMillis = (System.currentTimeMillis() - this.s) / 1000;
        if (jCurrentTimeMillis > 0) {
            C650330PWa.n.getClass();
            C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
            if (c650330PWaLIZ != null && (interfaceC1162704ZyGl1 = c650330PWaLIZ.gl1()) != null && (value = interfaceC1162704ZyGl1.getValue()) != null && value.intValue() == 2) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                str = "auto";
            } else {
                str = null;
            }
            C271180AdF.LJII(16, jCurrentTimeMillis, strLJJIIJZLJL, strLJJIIJZLJL, str);
        }
    }

    @Override // X.C0PWZ
    public final void LIZLLL(LiveWidget widget, C0PWW c0pww, C650350PWc ktvComponentCommonUIViewHolder, Function2<? super String, ? super JSONObject, Unit> seiSender) {
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ;
        InterfaceC312270C5u value;
        BehaviorSubject behaviorSubjectLJJIIJ;
        Disposable disposableSubscribe;
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ2;
        InterfaceC312270C5u value2;
        BehaviorSubject behaviorSubjectLIZ;
        Disposable disposableSubscribe2;
        Integer numValueOf;
        Integer num;
        Observable observableObserveOn;
        Disposable disposableSubscribe3;
        InterfaceC1162704Zy<Long> interfaceC1162704ZyHl1;
        Observable<AbstractC1443570nYm<Long>> observableOnValueChanged;
        NextLiveData<Integer> nextLiveData;
        InterfaceC1162704Zy<List<MusicPanel>> interfaceC1162704ZyAl1;
        Disposable disposableLl1;
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ;
        C0CCE value3;
        BehaviorSubject behaviorSubjectFj;
        Disposable disposableSubscribe4;
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ2;
        C0CCE value4;
        BehaviorSubject behaviorSubjectJj;
        Disposable disposableSubscribe5;
        C650350PWc c650350PWc;
        HSImageView hSImageView;
        HSImageView hSImageView2;
        ViewGroup viewGroup;
        ImageView imageView;
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(ktvComponentCommonUIViewHolder, "ktvComponentCommonUIViewHolder");
        Intrinsics.checkNotNullParameter(seiSender, "seiSender");
        this.s = System.currentTimeMillis();
        this.l = widget;
        this.b = c0pww;
        this.a = ktvComponentCommonUIViewHolder;
        this.i = (TextView) widget.findViewById(R.id.n2d);
        this.j = widget.findViewById(R.id.nzp);
        this.h = (TextView) widget.findViewById(R.id.by0);
        this.c = (ViewGroup) widget.findViewById(R.id.byx);
        this.d = widget.findViewById(R.id.byy);
        this.e = (HSImageView) widget.findViewById(R.id.byz);
        this.f = (TextView) widget.findViewById(R.id.by1);
        this.g = (TextView) widget.findViewById(R.id.wxz);
        C650350PWc c650350PWc2 = this.a;
        if (c650350PWc2 != null && (imageView = c650350PWc2.LJII) != null) {
            imageView.setImageResource(R.drawable.__res_0x7f086dc5);
        }
        ViewGroup viewGroup2 = this.c;
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(8);
        }
        C650350PWc c650350PWc3 = this.a;
        boolean z = false;
        if (c650350PWc3 != null && (viewGroup = c650350PWc3.LJFF) != null) {
            viewGroup.setVisibility(0);
        }
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        Integer numValueOf2 = null;
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(Uri.parse(C1927107Zy.LIZ((String) C668970Q5s.LLIIJLIL.getValue(null, C668970Q5s.LIZ[114]))));
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
        AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
        C650350PWc c650350PWc4 = this.a;
        if (c650350PWc4 != null && (hSImageView2 = c650350PWc4.LJIIIZ) != null) {
            hSImageView2.setController(abstractDraweeControllerBuild);
        }
        if (this.o && (c650350PWc = this.a) != null && (hSImageView = c650350PWc.LJIIIZ) != null) {
            hSImageView.setVisibility(0);
        }
        RxUtilKt.LIZIZ(Observable.timer(5000L, TimeUnit.MILLISECONDS).subscribeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) AFLambdaS357S0000000_5.get$arr$(105), 248)), this.k);
        C0PV9 c0pv9 = C0PV9.LIZ;
        TextView textView = this.i;
        c0pv9.getClass();
        C0PV9.LJII(textView);
        C0PV9.LJII(this.j);
        KtvContext.L1.getClass();
        if (C0PWP.LJIIJ()) {
            C0C62 c0c62LIZJ = C313670CBe.LIZJ();
            if (c0c62LIZJ != null && (interfaceC1702406epLLIIZ2 = c0c62LIZJ.LLIIZ()) != null && (value4 = interfaceC1702406epLLIIZ2.getValue()) != null && (behaviorSubjectJj = value4.jj()) != null && (disposableSubscribe5 = behaviorSubjectJj.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS488S0200000_15(widget, this, 100), 248))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe5, this.k);
            }
            C0C62 c0c62LIZJ2 = C313670CBe.LIZJ();
            if (c0c62LIZJ2 != null && (interfaceC1702406epLLIIZ = c0c62LIZJ2.LLIIZ()) != null && (value3 = interfaceC1702406epLLIIZ.getValue()) != null && (behaviorSubjectFj = value3.fj()) != null && (disposableSubscribe4 = behaviorSubjectFj.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS488S0200000_15(widget, this, 101), 248))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe4, this.k);
            }
        } else {
            C0C62 c0c62LIZJ3 = C313670CBe.LIZJ();
            if (c0c62LIZJ3 != null && (interfaceC1702406epLJJ2 = c0c62LIZJ3.LJJ()) != null && (value2 = interfaceC1702406epLJJ2.getValue()) != null && (behaviorSubjectLIZ = value2.LIZ()) != null && (disposableSubscribe2 = behaviorSubjectLIZ.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS488S0200000_15(widget, this, 102), 248))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe2, this.k);
            }
            C0C62 c0c62LIZJ4 = C313670CBe.LIZJ();
            if (c0c62LIZJ4 != null && (interfaceC1702406epLJJ = c0c62LIZJ4.LJJ()) != null && (value = interfaceC1702406epLJJ.getValue()) != null && (behaviorSubjectLJJIIJ = value.LJJIIJ()) != null && (disposableSubscribe = behaviorSubjectLJJIIJ.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS488S0200000_15(widget, this, 103), 248))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, this.k);
            }
        }
        if (c0pww != null) {
            c0pww.i = new ArrayList();
        }
        int i = C648360POl.g;
        C648360POl c648360POlLIZ = C269790Ab0.LIZ();
        if (c648360POlLIZ != null && (disposableLl1 = c648360POlLIZ.ll1(null, false, new AConsumerS102S0100000_15(this, 247))) != null) {
            RxUtilKt.LIZIZ(disposableLl1, this.k);
        }
        C307620Buv.f.getClass();
        C307620Buv c307620BuvLIZIZ = C269530Aaa.LIZIZ();
        if (c307620BuvLIZIZ != null && (interfaceC1162704ZyAl1 = c307620BuvLIZIZ.al1()) != null) {
            DataContextExtensionKt.LIZIZ(interfaceC1162704ZyAl1, new ALambdaS899S0100000_15(this, 565));
        }
        if (c0pww != null && (nextLiveData = c0pww.j) != null) {
            nextLiveData.observe(widget, new AObjectS153S0100000_15(this, 151));
        }
        KtvContext ktvContextLJI = C0PWP.LJI();
        if (ktvContextLJI != null && (interfaceC1162704ZyHl1 = ktvContextLJI.hl1()) != null && (observableOnValueChanged = interfaceC1162704ZyHl1.onValueChanged()) != null) {
            observableOnValueChanged.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 566), 248));
        }
        widget.dataCenter.observe("paid_live_hidden_link_multi_view", this, true);
        Observable observableLIZIZ = RxBus.LIZJ().LIZIZ(C0C5T.class);
        if (observableLIZIZ != null && (observableObserveOn = observableLIZIZ.observeOn(AndroidSchedulers.mainThread())) != null && (disposableSubscribe3 = observableObserveOn.subscribe(new AConsumerS102S0100000_15((Function1) new AudienceKtvComponentStrategy$onWidgetCreate$9(this), 248))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe3, this.k);
        }
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null) {
            numValueOf = Integer.valueOf(iInteractService.getCurrentScene());
        } else {
            numValueOf = null;
        }
        this.p = numValueOf;
        IInteractService iInteractService2 = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService2 != null) {
            numValueOf2 = Integer.valueOf(iInteractService2.getCurrentUiLayout());
        }
        this.q = numValueOf2;
        Integer num2 = this.p;
        if (num2 != null && num2.intValue() == 8 && (num = this.q) != null && num.intValue() == 7 && ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).dynamicFromAudience()) {
            z = true;
        }
        this.r = z;
        this.f6726t = true;
    }
}
