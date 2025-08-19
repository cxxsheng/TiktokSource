package X;

import Y.AActionS609S0100000_51;
import Y.ACListenerS74S0100000_37;
import Y.AConsumerS138S0100000_51;
import Y.AOSubscribeS786S0100000_51;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ixigua.commonui.view.NoDataViewFactory$ImgType;
import com.ixigua.nestedswiperefreshlayout.NestedSwipeRefreshLayout;
import com.ixigua.videomanage.entity.CreateVideoItem;
import com.ixigua.videomanage.entity.CreateVideoManageData;
import com.ixigua.videomanage.entity.InspireEarningItem;
import com.ixigua.videomanage.view.CreateTabRecyclerView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import t.TimonTransmit;

/* renamed from: X.1Gwf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public class C2352821Gwf extends AbstractC1775890wCm {
    public boolean A;
    public CreateVideoItem B;
    public int C;
    public int D;
    public Disposable E;
    public int F;
    public final InspireEarningItem G;
    public boolean H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f4936J;
    public int K;
    public final C2352751GwY L;
    public final C2352921Gwp M;
    public FragmentActivity k;
    public NestedSwipeRefreshLayout l;

    /* renamed from: m, reason: collision with root package name */
    public CreateTabRecyclerView f4937m;
    public C851590XMc n;
    public final List<CreateVideoItem> o = new ArrayList();
    public boolean p = false;
    public boolean q = true;
    public long r = 0;
    public String s = "";

    /* renamed from: t, reason: collision with root package name */
    public boolean f4938t = false;
    public boolean u;
    public int v;
    public String w;
    public boolean x;
    public boolean y;
    public C2352851Gwi z;

    @Override // X.AbstractC1775890wCm, X.AbstractC1778210wGW, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
    }

    public final String getUserId() {
        try {
            return C1345780l13.LIZ().LIZJ(this.k);
        } catch (Exception unused) {
            return "";
        }
    }

    public final void zV() {
        this.C = 0;
        this.q = true;
        EV();
    }

    public final boolean BV() {
        C281540Atx c281540Atx;
        Fragment fragment;
        FragmentActivity activity = getActivity();
        if (!(activity instanceof ActivityC2353011Gwy) || (c281540Atx = ((ActivityC2353011Gwy) activity).c) == null || (fragment = c281540Atx.f) == null || fragment != this) {
            return false;
        }
        return true;
    }

    public final void CV() {
        if (!this.p && !((ArrayList) this.o).isEmpty() && this.u) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (this.c && jCurrentTimeMillis - this.r > 1000) {
                EV();
            }
        }
    }

    public C2352821Gwf() {
        new HashSet();
        this.v = 1;
        this.w = "全部视频";
        new ArrayList();
        this.y = false;
        this.A = false;
        this.B = null;
        this.C = 0;
        this.D = 0;
        this.E = null;
        this.F = -1;
        this.G = new InspireEarningItem();
        this.H = true;
        this.I = 1;
        this.f4936J = false;
        this.K = 0;
        this.L = new C2352751GwY(this);
        this.M = new C2352921Gwp(this);
        new ACListenerS74S0100000_37(this, 0);
    }

    @Override // X.AbstractC1775890wCm, X.AbstractC1778210wGW, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (BV() && getActivity() != null) {
            if ("搜索页" == this.w && this.D == -1) {
                this.D = 0;
                C838680WoR.LIZ = "";
                getActivity().finish();
            } else if (this.A) {
                this.A = false;
                if (this.B != null) {
                    C1345780l13.LIZIZ().LIZ();
                    Observable.create(new AOSubscribeS786S0100000_51(this, 0)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(vV(Lifecycle.Event.ON_DESTROY)).subscribe(new Observer<CreateVideoItem>() { // from class: X.1Gwj
                        @Override // io.reactivex.Observer
                        public final void onComplete() {
                        }

                        @Override // io.reactivex.Observer
                        public final void onError(Throwable th) {
                        }

                        @Override // io.reactivex.Observer
                        public final void onSubscribe(Disposable disposable) {
                        }

                        @Override // io.reactivex.Observer
                        public final void onNext(CreateVideoItem createVideoItem) {
                            CreateVideoItem createVideoItem2 = createVideoItem;
                            if (createVideoItem2 != null) {
                                this.a.B.update(createVideoItem2);
                            }
                            C2352821Gwf c2352821Gwf = this.a;
                            int iWV = c2352821Gwf.wV(c2352821Gwf.B);
                            if (iWV >= 0) {
                                this.a.n.notifyItemChanged(iWV);
                            }
                        }
                    });
                }
            }
        }
    }

    @Override // X.AbstractC1778210wGW
    public final void uV() throws Resources.NotFoundException {
        C851590XMc c851590XMc;
        if (!this.p && ((ArrayList) this.o).isEmpty() && BV()) {
            zV();
        } else if (this.x) {
            this.x = false;
            GV();
        }
        if (!this.p && (c851590XMc = this.n) != null) {
            if (c851590XMc.j.size() != ((ArrayList) this.o).size()) {
                GV();
            } else {
                this.n.notifyDataSetChanged();
            }
        }
    }

    public final void EV() {
        if (((ArrayList) this.o).isEmpty()) {
            this.q = true;
        }
        this.p = true;
        this.f4937m.LJ();
        if (this.q && ((ArrayList) this.o).isEmpty()) {
            this.f4937m.LJIJ();
        }
        if (!this.q && !((ArrayList) this.o).isEmpty()) {
        }
        if (this.E != null && C2352711GwU.LIZ == this.F) {
            return;
        }
        C1345780l13.LIZIZ().LIZ();
        Disposable disposable = this.E;
        if (disposable != null) {
            disposable.dispose();
        }
        this.F = C2352711GwU.LIZ;
        this.E = Observable.create(new AOSubscribeS786S0100000_51(this, 1)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(vV(Lifecycle.Event.ON_DESTROY)).subscribe(new AConsumerS138S0100000_51(this, 0), new AConsumerS138S0100000_51(this, 1), new AActionS609S0100000_51(this, 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0WQd] */
    public final void GV() throws Resources.NotFoundException {
        if (!this.c) {
            this.x = true;
            return;
        }
        this.f4937m.LJIILL();
        if (CollectionUtils.isEmpty(this.o)) {
            AbstractC1902620zVB abstractC1902620zVB = this.f4937m.f;
            if (abstractC1902620zVB != null && abstractC1902620zVB.LJIIIIZZ != 1) {
                abstractC1902620zVB.LJIIIIZZ = 1;
                abstractC1902620zVB.LIZ.setVisibility(8);
            }
            C1345780l13.LIZIZ().LIZ();
            final Context context = getContext();
            ?? r3 = new LinearLayout(context) { // from class: X.0WQd
                public ImageView a;
                public TextView b;
                public TextView c;
                public TextView d;
                public int e;

                public void setBtnActionBackground(int i) {
                    TextView textView = this.d;
                    if (textView == null) {
                        return;
                    }
                    textView.setBackgroundResource(i);
                }

                public void setBtnActionColor(int i) {
                    TextView textView = this.d;
                    if (textView == null) {
                        return;
                    }
                    textView.setTextColor(i);
                }

                public void setButtonOption(C827190WQg c827190WQg) {
                    if (c827190WQg == null) {
                        this.d.setVisibility(8);
                    } else {
                        c827190WQg.getClass();
                    }
                }

                public void setSubTitleColor(int i) {
                    TextView textView = this.c;
                    if (textView == null) {
                        return;
                    }
                    textView.setTextColor(i);
                }

                public void setSubTitleListener(View.OnClickListener onClickListener) {
                    TextView textView = this.c;
                    if (textView == null) {
                        return;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, onClickListener);
                }

                public void setTitleColor(int i) {
                    TextView textView = this.b;
                    if (textView == null) {
                        return;
                    }
                    textView.setTextColor(i);
                }

                public void setTitleListener(View.OnClickListener onClickListener) {
                    TextView textView = this.b;
                    if (textView == null) {
                        return;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, onClickListener);
                }

                {
                    super(context);
                    View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0a04, this);
                    this.a = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.m_a_res_0x7f0a595e);
                    this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._2si_res_0x7f0abaf6);
                    this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._2sj_res_0x7f0abaf7);
                    this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.clc);
                }

                @Override // android.view.View
                public final boolean onTouchEvent(MotionEvent motionEvent) {
                    Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                    if (boolValueOf != null) {
                        boolean zBooleanValue = boolValueOf.booleanValue();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                v2.LIZJ(zBooleanValue, motionEvent, this);
                            }
                        } catch (Exception unused) {
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }

                public void setTextOption(C827180WQf c827180WQf) {
                    if (c827180WQf == null) {
                        return;
                    }
                    if (!TextUtils.isEmpty(c827180WQf.LIZ)) {
                        this.b.setText(c827180WQf.LIZ);
                        this.b.setVisibility(0);
                    } else {
                        this.b.setVisibility(8);
                    }
                    if (!TextUtils.isEmpty(null)) {
                        this.c.setText((CharSequence) null);
                        this.c.setVisibility(0);
                    } else {
                        this.c.setVisibility(8);
                    }
                }

                public void setImgOption(C827170WQe c827170WQe) {
                    if (c827170WQe == null) {
                        return;
                    }
                    switch (C2353331GxU.LIZ[c827170WQe.LIZ.ordinal()]) {
                        case 1:
                            this.e = R.drawable.__res_0x7f0873d6;
                            break;
                        case 2:
                            this.e = R.drawable.__res_0x7f0873d7;
                            break;
                        case 3:
                            this.e = R.drawable.__res_0x7f0873d4;
                            break;
                        case 4:
                            this.e = R.drawable.__res_0x7f0873d5;
                            break;
                        case 5:
                            this.e = R.drawable.__res_0x7f0873d4;
                            break;
                        case 6:
                            this.e = R.drawable.__res_0x7f0873d4;
                            break;
                        case 7:
                            this.e = R.drawable.__res_0x7f0873d4;
                            break;
                    }
                    this.a.setImageResource(this.e);
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.a.getLayoutParams();
                    int i = c827170WQe.LIZIZ;
                    if (i >= 0) {
                        marginLayoutParams.setMargins(0, i, 0, 0);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a, marginLayoutParams);
                }
            };
            NoDataViewFactory$ImgType noDataViewFactory$ImgType = NoDataViewFactory$ImgType.NOT_ARTICLE;
            C827170WQe c827170WQe = new C827170WQe();
            c827170WQe.LIZ = noDataViewFactory$ImgType;
            String string = getResources().getString(R.string.__res_0x7f11b70a);
            C827180WQf c827180WQf = new C827180WQf();
            c827180WQf.LIZ = string;
            r3.setButtonOption(null);
            r3.setImgOption(c827170WQe);
            r3.setTextOption(c827180WQf);
            this.f4937m.LJIJJ(r3);
        } else {
            this.f4937m.LJ();
        }
        C851590XMc c851590XMc = this.n;
        if (c851590XMc != null) {
            c851590XMc.notifyDataSetChanged();
        }
        if (!((ArrayList) this.o).isEmpty() && this.y) {
            this.f4937m.scrollToPosition(0);
            this.y = false;
        }
    }

    public final int wV(CreateVideoItem createVideoItem) {
        if (createVideoItem == null) {
            return -1;
        }
        long j = createVideoItem.mGroupId;
        int size = ((ArrayList) this.o).size();
        for (int i = 0; i < size; i++) {
            CreateVideoItem createVideoItem2 = (CreateVideoItem) ((ArrayList) this.o).get(i);
            if (createVideoItem2 != null && createVideoItem2.mGroupId == j) {
                return i;
            }
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ixigua.videomanage.entity.CreateVideoItem FV(com.ixigua.videomanage.entity.CreateVideoItem r7) {
        /*
            r6 = 0
            if (r7 != 0) goto L4
            return r6
        L4:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r3.add(r7)
            boolean r0 = r3.isEmpty()
            r4 = 0
            if (r0 != 0) goto Lae
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            r2 = 0
        L19:
            int r0 = r3.size()
            if (r2 >= r0) goto L31
            java.lang.Object r0 = r3.get(r2)
            com.ixigua.videomanage.entity.CreateVideoItem r0 = (com.ixigua.videomanage.entity.CreateVideoItem) r0
            long r0 = r0.mGroupId
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r5.add(r0)
            int r2 = r2 + 1
            goto L19
        L31:
            java.util.HashMap r3 = new java.util.HashMap     // Catch: java.lang.Throwable -> Lb0
            r3.<init>()     // Catch: java.lang.Throwable -> Lb0
            java.lang.String r1 = "gids"
            java.lang.String r0 = r5.toString()     // Catch: java.lang.Throwable -> Lb0
            r3.put(r1, r0)     // Catch: java.lang.Throwable -> Lb0
            X.0zV7 r2 = X.C1345780l13.LIZIZ()     // Catch: java.lang.Throwable -> Lb0
            java.lang.String r1 = "https://aweme.snssdk.com"
            java.lang.Class<com.ixigua.videomanage.network.IVideoManageApi> r0 = com.ixigua.videomanage.network.IVideoManageApi.class
            java.lang.Object r0 = r2.LIZIZ(r0, r1)     // Catch: java.lang.Throwable -> Lb0
            com.ixigua.videomanage.network.IVideoManageApi r0 = (com.ixigua.videomanage.network.IVideoManageApi) r0     // Catch: java.lang.Throwable -> Lb0
            com.bytedance.retrofit2.Call r0 = r0.getSingleUserVideo(r3)     // Catch: java.lang.Throwable -> Lb0
            com.bytedance.retrofit2.SsResponse r0 = r0.execute()     // Catch: java.lang.Throwable -> Lb0
            java.lang.Object r2 = r0.body()     // Catch: java.lang.Throwable -> Lb0
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Throwable -> Lb0
            boolean r0 = com.bytedance.common.utility.StringUtils.isEmpty(r2)     // Catch: java.lang.Throwable -> Lb0
            if (r0 != 0) goto Lae
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> Lb0
            r1.<init>(r2)     // Catch: java.lang.Throwable -> Lb0
            java.lang.String r0 = "code"
            int r0 = r1.optInt(r0)     // Catch: java.lang.Throwable -> Lb0
            if (r0 != 0) goto Lae
            java.lang.String r0 = "data"
            org.json.JSONObject r3 = r1.optJSONObject(r0)     // Catch: java.lang.Throwable -> Lb0
            if (r3 == 0) goto Lae
            java.util.Iterator r2 = r3.keys()     // Catch: java.lang.Throwable -> Lb0
            com.ixigua.videomanage.entity.CreateVideoManageData r5 = new com.ixigua.videomanage.entity.CreateVideoManageData     // Catch: java.lang.Throwable -> Lb0
            r5.<init>()     // Catch: java.lang.Throwable -> Lb0
        L7f:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> Lac
            if (r0 == 0) goto Lb5
            java.lang.Object r0 = r2.next()     // Catch: java.lang.Throwable -> Lac
            java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch: java.lang.Throwable -> Lac
            java.lang.Object r0 = r3.get(r0)     // Catch: java.lang.Throwable -> Lac
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> Lac
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> Lac
            r1.<init>(r0)     // Catch: java.lang.Throwable -> Lac
            com.ixigua.videomanage.entity.CreateVideoItem r1 = com.ixigua.videomanage.entity.CreateVideoItem.parseItemData(r1, r4)     // Catch: java.lang.Throwable -> Lac
            if (r1 == 0) goto L7f
            boolean r0 = r1.isValid()     // Catch: java.lang.Throwable -> Lac
            if (r0 == 0) goto L7f
            java.util.List<com.ixigua.videomanage.entity.CreateVideoItem> r0 = r5.mVideoList     // Catch: java.lang.Throwable -> Lac
            r0.add(r1)     // Catch: java.lang.Throwable -> Lac
            goto L7f
        Lac:
            r0 = move-exception
            goto Lb2
        Lae:
            r5 = r6
            goto Lb5
        Lb0:
            r0 = move-exception
            r5 = r6
        Lb2:
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        Lb5:
            java.util.List<com.ixigua.videomanage.entity.CreateVideoItem> r1 = r5.mVideoList
            if (r1 == 0) goto Lc6
            int r0 = r1.size()
            if (r0 <= 0) goto Lc6
            java.lang.Object r0 = r1.get(r4)
            com.ixigua.videomanage.entity.CreateVideoItem r0 = (com.ixigua.videomanage.entity.CreateVideoItem) r0
            return r0
        Lc6:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2352821Gwf.FV(com.ixigua.videomanage.entity.CreateVideoItem):com.ixigua.videomanage.entity.CreateVideoItem");
    }

    public final void AV(Object obj) {
        List arrayList;
        CreateVideoManageData createVideoManageData;
        boolean z;
        List<CreateVideoItem> listLIZ;
        boolean z2;
        if (this.d && this.f4937m != null) {
            NestedSwipeRefreshLayout nestedSwipeRefreshLayout = this.l;
            if (nestedSwipeRefreshLayout != null && nestedSwipeRefreshLayout.LIZIZ()) {
                nestedSwipeRefreshLayout.e.LJ(false, true);
            }
            AbstractC1902620zVB abstractC1902620zVB = this.f4937m.f;
            if (abstractC1902620zVB != null && abstractC1902620zVB.LJIIIIZZ != 1) {
                abstractC1902620zVB.LJIIIIZZ = 1;
                abstractC1902620zVB.LIZ.setVisibility(8);
            }
            this.p = false;
            if (obj instanceof CreateVideoManageData) {
                createVideoManageData = (CreateVideoManageData) obj;
                arrayList = createVideoManageData.mVideoList;
            } else {
                arrayList = new ArrayList();
                createVideoManageData = null;
            }
            this.y = false;
            new ArrayList();
            if (this.q) {
                ((ArrayList) this.o).clear();
                listLIZ = C0UY0.LIZ(this.o, arrayList);
                this.y = true;
                this.q = false;
                if (createVideoManageData != null && createVideoManageData.mHasMore) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.u = z2;
            } else {
                if (createVideoManageData != null && createVideoManageData.mHasMore) {
                    z = true;
                } else {
                    z = false;
                }
                this.u = z;
                listLIZ = C0UY0.LIZ(this.o, arrayList);
            }
            if (!listLIZ.isEmpty()) {
                boolean z3 = this.H;
                if (z3 || !this.f4936J) {
                    int i = this.K;
                    if (i >= 0) {
                        this.G.updateData(i, z3);
                        int size = ((ArrayList) this.o).size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                if (((CreateVideoItem) ((ArrayList) this.o).get(i2)).mCellType == 6) {
                                    break;
                                } else {
                                    i2++;
                                }
                            } else {
                                ((ArrayList) this.o).add(0, this.G);
                                break;
                            }
                        }
                    } else {
                        ((ArrayList) this.o).remove(this.G);
                    }
                }
                ((ArrayList) this.o).addAll(listLIZ);
            } else if (!this.q) {
                this.r = System.currentTimeMillis();
            }
            if (4 == this.v) {
                Collections.sort(this.o, new Comparator<CreateVideoItem>() { // from class: X.1Gwn
                    @Override // java.util.Comparator
                    public final int compare(CreateVideoItem createVideoItem, CreateVideoItem createVideoItem2) {
                        CreateVideoItem createVideoItem3 = createVideoItem;
                        CreateVideoItem createVideoItem4 = createVideoItem2;
                        if (createVideoItem3 == null) {
                            return 1;
                        }
                        if (createVideoItem4 != null) {
                            if (createVideoItem3.equals(createVideoItem4)) {
                                return 0;
                            }
                            if (createVideoItem3.mDraftUpdateTime - createVideoItem4.mDraftUpdateTime <= 0) {
                                return 1;
                            }
                            return -1;
                        }
                        return -1;
                    }
                });
            }
            if (this.u) {
                if (listLIZ.isEmpty()) {
                    AbstractC1902620zVB abstractC1902620zVB2 = this.f4937m.f;
                    if (abstractC1902620zVB2 != null && abstractC1902620zVB2.LJIIIIZZ != 1) {
                        abstractC1902620zVB2.LJIIIIZZ = 1;
                        abstractC1902620zVB2.LIZ.setVisibility(8);
                    }
                } else {
                    this.f4937m.LJJIFFI();
                }
            } else {
                CreateTabRecyclerView createTabRecyclerView = this.f4937m;
                String string = getString(R.string.__res_0x7f111fd0);
                AbstractC1902620zVB abstractC1902620zVB3 = createTabRecyclerView.f;
                if (abstractC1902620zVB3 != null && (!TextUtils.equals(abstractC1902620zVB3.LIZIZ.getText(), string) || abstractC1902620zVB3.LJIIIIZZ != 5)) {
                    abstractC1902620zVB3.LJIIIIZZ = 5;
                    abstractC1902620zVB3.LIZ.setVisibility(0);
                    abstractC1902620zVB3.LIZLLL.setVisibility(8);
                    abstractC1902620zVB3.LJ.setVisibility(0);
                    abstractC1902620zVB3.LIZJ.setVisibility(8);
                    abstractC1902620zVB3.LIZIZ.setText(string);
                    UIUtils.setViewVisibility(abstractC1902620zVB3.LIZIZ, 0);
                    View view = abstractC1902620zVB3.LJFF;
                    if (view != null) {
                        view.setVisibility(8);
                    }
                    View view2 = abstractC1902620zVB3.LJI;
                    if (view2 != null) {
                        view2.setVisibility(0);
                    }
                    View view3 = abstractC1902620zVB3.LJII;
                    if (view3 != null) {
                        view3.setVisibility(0);
                    }
                }
            }
            GV();
        }
    }

    public final void HV(final CreateVideoItem createVideoItem, final boolean z) {
        int i;
        if (createVideoItem != null && this.f4937m != null) {
            int iIndexOf = ((ArrayList) this.o).indexOf(createVideoItem) + this.f4937m.getHeaderViewsCount();
            int firstVisiblePosition = this.f4937m.getFirstVisiblePosition();
            int lastVisiblePosition = this.f4937m.getLastVisiblePosition();
            if (iIndexOf >= 0 && iIndexOf >= firstVisiblePosition && iIndexOf <= lastVisiblePosition && (i = iIndexOf - firstVisiblePosition) >= 0 && i < this.f4937m.getChildCount()) {
                final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.f4937m, i);
                ObjectAnimator duration = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "alpha", 1.0f, 0.0f).setDuration(150L);
                final int height = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getHeight();
                ValueAnimator duration2 = ValueAnimator.ofInt(height, 1).setDuration(200L);
                duration2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, height) { // from class: X.03Xu
                    public final View a;
                    public final int b = 0;
                    public final ViewGroup.LayoutParams c;

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                        if (this.b != 1) {
                            ViewGroup.LayoutParams layoutParams = this.c;
                            layoutParams.height = iIntValue;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a, layoutParams);
                            return;
                        }
                        throw null;
                    }

                    {
                        this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                    }
                });
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.play(duration2).after(duration);
                final C2352921Gwp c2352921Gwp = this.M;
                TimonTransmit.android_animation_Animator_addListener(animatorSet, new C2352941Gwr(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, height, c2352921Gwp) { // from class: X.1Gwg
                    public DelegateAnimatorListener _d_p;

                    @Override // X.C2352941Gwr, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        AbstractC1902620zVB abstractC1902620zVB;
                        if (this.i.f4937m == null) {
                            return;
                        }
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setAlpha(1.0f);
                        ((ArrayList) this.i.o).remove(createVideoItem);
                        if (((ArrayList) this.i.o).isEmpty() && (abstractC1902620zVB = this.i.f4937m.f) != null && abstractC1902620zVB.LJIIIIZZ != 1) {
                            abstractC1902620zVB.LJIIIIZZ = 1;
                            abstractC1902620zVB.LIZ.setVisibility(8);
                        }
                        if (z) {
                            InterfaceC838690WoS interfaceC838690WoSLIZ = C1345780l13.LIZ();
                            FragmentActivity fragmentActivity = this.i.k;
                            interfaceC838690WoSLIZ.showToast(fragmentActivity, fragmentActivity.getResources().getString(R.string.__res_0x7f112339));
                        }
                        super.onAnimationEnd(animator);
                    }
                });
                animatorSet.setInterpolator(new LinearInterpolator());
                animatorSet.start();
            }
        }
    }

    public final void xV(CreateVideoItem createVideoItem, final String str) {
        boolean z;
        if (createVideoItem != null && !StringUtils.isEmpty(str)) {
            final long j = createVideoItem.mGroupId;
            if (this.z == null) {
                this.z = new C2352851Gwi();
            }
            ProgressDialog progressDialog = this.z.a;
            if (progressDialog != null && progressDialog.isShowing()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                C2352851Gwi c2352851Gwi = this.z;
                QmiHandler.removeCallbacks2(c2352851Gwi.d, c2352851Gwi.e);
                ProgressDialog progressDialog2 = c2352851Gwi.a;
                if (progressDialog2 != null) {
                    progressDialog2.dismiss();
                }
                TextView textView = c2352851Gwi.c;
                if (textView != null) {
                    textView.setVisibility(8);
                }
            }
            C2352851Gwi c2352851Gwi2 = this.z;
            c2352851Gwi2.b = 0;
            FragmentActivity fragmentActivity = this.k;
            if (fragmentActivity == null) {
                c2352851Gwi2.a = null;
            } else {
                ProgressDialog progressDialog3 = c2352851Gwi2.a;
                if (progressDialog3 == null || !progressDialog3.isShowing()) {
                    if (c2352851Gwi2.a == null) {
                        c2352851Gwi2.a = new ProgressDialog(fragmentActivity);
                    }
                    GlobalProxyLancet.com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(c2352851Gwi2.a, null);
                    c2352851Gwi2.a.setCanceledOnTouchOutside(false);
                    c2352851Gwi2.a.setCancelable(true);
                    try {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(c2352851Gwi2.a);
                    } catch (Exception unused) {
                    }
                    c2352851Gwi2.a.setContentView(R.layout.__res_0x7f0d450c);
                    c2352851Gwi2.a.getWindow().setBackgroundDrawable(fragmentActivity.getResources().getDrawable(R.drawable.__res_0x7f0874da));
                    Resources resources = fragmentActivity.getResources();
                    TextView textView2 = (TextView) c2352851Gwi2.a.findViewById(R.id.loading);
                    c2352851Gwi2.c = textView2;
                    textView2.setGravity(17);
                    c2352851Gwi2.c.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f060915));
                    if (c2352851Gwi2.b > 0) {
                        c2352851Gwi2.c.setVisibility(0);
                        c2352851Gwi2.c.setText(c2352851Gwi2.b);
                    } else {
                        c2352851Gwi2.c.setVisibility(8);
                    }
                }
            }
            final C2352811Gwe c2352811Gwe = new C2352811Gwe(this, str, createVideoItem);
            if (j > 0) {
                Observable.create(new ObservableOnSubscribe<Object>() { // from class: X.1GiQ
                    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
                    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
                    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
                    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
                    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
                    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
                     */
                    /* JADX WARN: Removed duplicated region for block: B:26:0x005c A[Catch: all -> 0x00a1, TRY_LEAVE, TryCatch #0 {all -> 0x00a1, blocks: (B:3:0x0004, B:7:0x0014, B:9:0x001a, B:25:0x004d, B:30:0x0064, B:32:0x006a, B:34:0x0071, B:36:0x0083, B:38:0x0089, B:40:0x008f, B:42:0x0095, B:33:0x006e, B:10:0x001d, B:21:0x0040, B:13:0x0024, B:15:0x002c, B:16:0x002f, B:18:0x0037, B:19:0x003a, B:22:0x0043, B:24:0x004b, B:26:0x005c), top: B:48:0x0004 }] */
                    @Override // io.reactivex.ObservableOnSubscribe
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void subscribe(io.reactivex.ObservableEmitter<java.lang.Object> r11) {
                        /*
                            r10 = this;
                            long r1 = r1
                            java.lang.String r4 = r3
                            int r0 = r4.hashCode()     // Catch: java.lang.Throwable -> La1
                            r8 = 0
                            java.lang.String r3 = "action_publish"
                            java.lang.String r6 = "action_revoke"
                            java.lang.String r5 = "action_recover"
                            r9 = 1
                            switch(r0) {
                                case -833110949: goto L1d;
                                case 723212661: goto L24;
                                case 1096596436: goto L2f;
                                case 1497711791: goto L3a;
                                case 1526286300: goto L43;
                                case 2143890438: goto L14;
                                default: goto L13;
                            }
                        L13:
                            goto L5c
                        L14:
                            boolean r0 = r4.equals(r3)     // Catch: java.lang.Throwable -> La1
                            if (r0 == 0) goto L5c
                            java.lang.String r0 = X.C2343861GiD.LJ     // Catch: java.lang.Throwable -> La1
                            goto L4d
                        L1d:
                            boolean r0 = r4.equals(r5)     // Catch: java.lang.Throwable -> La1
                            if (r0 == 0) goto L5c
                            goto L40
                        L24:
                            java.lang.String r0 = "action_unsettop"
                            boolean r0 = r4.equals(r0)     // Catch: java.lang.Throwable -> La1
                            if (r0 == 0) goto L5c
                            java.lang.String r0 = X.C2343861GiD.LIZJ     // Catch: java.lang.Throwable -> La1
                            goto L4d
                        L2f:
                            java.lang.String r0 = "action_delete"
                            boolean r0 = r4.equals(r0)     // Catch: java.lang.Throwable -> La1
                            if (r0 == 0) goto L5c
                            java.lang.String r0 = X.C2343861GiD.LIZ     // Catch: java.lang.Throwable -> La1
                            goto L4d
                        L3a:
                            boolean r0 = r4.equals(r6)     // Catch: java.lang.Throwable -> La1
                            if (r0 == 0) goto L5c
                        L40:
                            java.lang.String r0 = X.C2343861GiD.LIZLLL     // Catch: java.lang.Throwable -> La1
                            goto L4d
                        L43:
                            java.lang.String r0 = "action_settop"
                            boolean r0 = r4.equals(r0)     // Catch: java.lang.Throwable -> La1
                            if (r0 == 0) goto L5c
                            java.lang.String r0 = X.C2343861GiD.LIZIZ     // Catch: java.lang.Throwable -> La1
                        L4d:
                            com.ixigua.utility.UrlBuilder r7 = new com.ixigua.utility.UrlBuilder     // Catch: java.lang.Throwable -> La1
                            r7.<init>(r0)     // Catch: java.lang.Throwable -> La1
                            java.lang.String r0 = "gid"
                            r7.addParam(r0, r1)     // Catch: java.lang.Throwable -> La1
                            boolean r0 = r6.equals(r4)     // Catch: java.lang.Throwable -> La1
                            goto L5f
                        L5c:
                            java.lang.String r0 = X.C2343861GiD.LIZ     // Catch: java.lang.Throwable -> La1
                            goto L4d
                        L5f:
                            java.lang.String r1 = "is_hide"
                            if (r0 == 0) goto L64
                            goto L6e
                        L64:
                            boolean r0 = r5.equals(r4)     // Catch: java.lang.Throwable -> La1
                            if (r0 == 0) goto L71
                            r7.addParam(r1, r8)     // Catch: java.lang.Throwable -> La1
                            goto L71
                        L6e:
                            r7.addParam(r1, r9)     // Catch: java.lang.Throwable -> La1
                        L71:
                            X.0zV7 r1 = X.C1345780l13.LIZIZ()     // Catch: java.lang.Throwable -> La1
                            java.lang.String r0 = r7.build()     // Catch: java.lang.Throwable -> La1
                            java.lang.String r2 = r1.executeGet(r0)     // Catch: java.lang.Throwable -> La1
                            boolean r0 = com.bytedance.common.utility.StringUtils.isEmpty(r2)     // Catch: java.lang.Throwable -> La1
                            if (r0 != 0) goto La5
                            boolean r0 = r6.equals(r4)     // Catch: java.lang.Throwable -> La1
                            if (r0 != 0) goto La6
                            boolean r0 = r5.equals(r4)     // Catch: java.lang.Throwable -> La1
                            if (r0 != 0) goto La6
                            boolean r0 = r3.equals(r4)     // Catch: java.lang.Throwable -> La1
                            if (r0 != 0) goto La6
                            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> La1
                            r1.<init>(r2)     // Catch: java.lang.Throwable -> La1
                            java.lang.String r0 = "message"
                            java.lang.String r2 = r1.optString(r0)     // Catch: java.lang.Throwable -> La1
                            goto La6
                        La1:
                            r0 = move-exception
                            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
                        La5:
                            r2 = 0
                        La6:
                            r11.onNext(r2)
                            r11.onComplete()
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C2343991GiQ.subscribe(io.reactivex.ObservableEmitter):void");
                    }
                }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<Object>() { // from class: X.1Gwl
                    @Override // io.reactivex.Observer
                    public final void onComplete() {
                    }

                    @Override // io.reactivex.Observer
                    public final void onSubscribe(Disposable disposable) {
                    }

                    @Override // io.reactivex.Observer
                    public final void onError(Throwable th) {
                        C0UY1 c0uy1 = c2352811Gwe;
                        if (c0uy1 != null) {
                            ((C2352811Gwe) c0uy1).LIZ("");
                        }
                    }

                    @Override // io.reactivex.Observer
                    public final void onNext(Object obj) {
                        String str2;
                        C0UY1 c0uy1 = c2352811Gwe;
                        if (c0uy1 != null) {
                            if (obj instanceof String) {
                                str2 = (String) obj;
                            } else {
                                str2 = "";
                            }
                            ((C2352811Gwe) c0uy1).LIZ(str2);
                        }
                    }
                });
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    @Override // X.AbstractC1778210wGW, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r7, android.os.Bundle r8) {
        /*
            Method dump skipped, instructions count: 296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2352821Gwf.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d441d, viewGroup, false);
        this.l = (NestedSwipeRefreshLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.s73);
        this.f4937m = (CreateTabRecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.recycler_view);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        super.onActivityResult(i, i2, intent);
        if (this.d && BV() && 1 == i && i2 == -1 && "搜索页" == this.w) {
            this.D = -1;
        }
        SceneContextTracker.pop(zPush);
    }
}
