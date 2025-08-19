package X;

import Y.ACListenerS55S0100000_18;
import Y.AObjectS498S0100000_18;
import Y.ASListenerS10S0100000_18;
import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.Lists;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.LogPbBean;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.property.FixCameraPerformanceStatistic;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVRecommendHashTagResponse;
import com.ss.android.ugc.aweme.shortvideo.TitleModule;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.mob.HashTagMobHelper;
import com.ss.android.ugc.aweme.shortvideo.model.AVSearchChallengeList;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.view.HashTagMentionEditText;
import com.ss.android.ugc.aweme.video.hashtag.FakeHorizontalHashTagListModule;
import com.ss.android.ugc.aweme.video.hashtag.HorizontalHashTagListModule;
import com.ss.android.ugc.aweme.video.hashtag.helper.HashTagDataHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0U2d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C769960U2d implements InterfaceC1333920khv, C0U32, Observer<AVRecommendHashTagResponse>, C0U33 {
    public final ViewGroup a;
    public final RecyclerView b;
    public final ViewGroup c;
    public final ViewGroup d;
    public final ViewGroup e;
    public final DmtStatusView f;
    public final TitleModule g;
    public String h;
    public InterfaceC770090U2q i;
    public InterfaceC770130U2u j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public C0U4D f2315m;
    public final ArrayList<C0U4F> n = new ArrayList<>();
    public boolean o = true;
    public C738400Sr5 p;
    public AbstractC770040U2l q;
    public HashTagMobHelper r;
    public final String s;

    /* renamed from: t, reason: collision with root package name */
    public final FakeHorizontalHashTagListModule f2316t;
    public InterfaceC770170U2y u;
    public HashTagMentionEditText v;
    public InputMethodManager w;
    public final EditReportModel x;
    public final VideoPublishEditModel y;
    public InterfaceC746820TBd z;

    public final void LIZ() {
        LIZIZ();
        this.n.clear();
        this.f2315m.notifyDataSetChanged();
    }

    public final void LIZIZ() {
        InterfaceC770170U2y interfaceC770170U2y;
        ViewGroup viewGroup = this.c;
        if (viewGroup != null) {
            if (viewGroup.getVisibility() != 8 && (interfaceC770170U2y = this.u) != null) {
                interfaceC770170U2y.gone();
            }
            this.c.setVisibility(8);
            this.d.setVisibility(0);
        }
    }

    @Override // X.InterfaceC1333920khv
    public final void LLIIIILZ() {
        this.f.setVisibility(0);
        this.b.setVisibility(8);
        this.f.showLoading();
    }

    @Override // X.InterfaceC1333920khv
    public final void Ab(Exception exc) {
        this.f.setVisibility(0);
        this.b.setVisibility(8);
        this.f.showError();
    }

    public final void LIZJ(HashTagMentionEditText hashTagMentionEditText) {
        hashTagMentionEditText.requestFocus();
        if (this.w == null) {
            this.w = (InputMethodManager) hashTagMentionEditText.getContext().getSystemService("input_method");
        }
        InputMethodManager inputMethodManager = this.w;
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(hashTagMentionEditText, 0);
        }
    }

    public final void LJI(AVRecommendHashTagResponse aVRecommendHashTagResponse) {
        List<C0U4F> listLIZIZ = HashTagDataHandler.LIZIZ(aVRecommendHashTagResponse);
        if (listLIZIZ.isEmpty()) {
            this.f.setVisibility(8);
            this.b.setVisibility(8);
            return;
        }
        this.f.setVisibility(8);
        this.b.setVisibility(0);
        this.n.clear();
        this.n.addAll(listLIZIZ);
        this.f2315m.notifyDataSetChanged();
        this.b.scrollToPosition(0);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        if (obj != null) {
            AVRecommendHashTagResponse aVRecommendHashTagResponseQh = this.i.Qh();
            if (aVRecommendHashTagResponseQh == null) {
                this.f.setVisibility(8);
                this.b.setVisibility(8);
                return;
            }
            FakeHorizontalHashTagListModule fakeHorizontalHashTagListModule = this.f2316t;
            if (fakeHorizontalHashTagListModule != null) {
                fakeHorizontalHashTagListModule.LIZIZ(aVRecommendHashTagResponseQh);
            }
            String str = this.h;
            if (str == null || !str.endsWith("#")) {
                return;
            }
            LJI(aVRecommendHashTagResponseQh);
        }
    }

    @Override // X.C0U32
    public final void J(AVChallenge aVChallenge) {
        LIZ();
        this.k = false;
        HashTagMentionEditText hashTagMentionEditText = this.g.LIZIZ;
        int selectionStart = hashTagMentionEditText.getSelectionStart();
        if (selectionStart < 0) {
            return;
        }
        String strSubstring = hashTagMentionEditText.getText().toString().substring(0, selectionStart);
        if (C763440TqN.LIZ(strSubstring) || strSubstring.endsWith("#")) {
            C757540Tgr c757540TgrLIZ = C0TYL.LIZ(strSubstring, aVChallenge.getChallengeName());
            InterfaceC746820TBd interfaceC746820TBd = this.z;
            if (interfaceC746820TBd != null) {
                ((C746810TBc) interfaceC746820TBd).LIZ(aVChallenge, true);
            }
            hashTagMentionEditText.getText().replace(strSubstring.lastIndexOf("#"), selectionStart, c757540TgrLIZ.LIZJ);
            hashTagMentionEditText.LIZJ(aVChallenge, c757540TgrLIZ.LIZJ.trim());
            hashTagMentionEditText.LJIIZILJ(true);
            LIZJ(hashTagMentionEditText);
            C755570Tdg.LIZ(aVChallenge, true);
        }
    }

    public final void LJ(AVChallenge aVChallenge) {
        String string;
        if (aVChallenge == null) {
            return;
        }
        HashTagMentionEditText hashTagMentionEditText = this.g.LIZIZ;
        Editable text = hashTagMentionEditText.getText();
        if (text == null) {
            string = "";
        } else {
            string = text.toString();
        }
        if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(aVChallenge.challengeName) && string.contains(aVChallenge.challengeName)) {
            return;
        }
        C757540Tgr c757540TgrLIZ = C0TYL.LIZ("", aVChallenge.getChallengeName());
        hashTagMentionEditText.getText().append((CharSequence) c757540TgrLIZ.LIZJ);
        hashTagMentionEditText.LJIIZILJ(true);
        LIZJ(hashTagMentionEditText);
        String strTrim = c757540TgrLIZ.LIZJ.trim();
        if (!C763440TqN.LIZ(strTrim)) {
            hashTagMentionEditText.LIZJ(aVChallenge, strTrim);
        }
        C755570Tdg.LIZ(aVChallenge, true);
    }

    public final void LJFF(String str) {
        InterfaceC770170U2y interfaceC770170U2y;
        if (C2317371Fga.LJIJI.isChildrenMode()) {
            return;
        }
        if (this.c.getVisibility() != 0 && (interfaceC770170U2y = this.u) != null) {
            interfaceC770170U2y.LIZ();
        }
        this.e.setVisibility(8);
        this.c.setVisibility(0);
        if (TextUtils.isEmpty(str)) {
            AVRecommendHashTagResponse aVRecommendHashTagResponseQh = this.i.Qh();
            if (this.o && aVRecommendHashTagResponseQh != null) {
                this.o = false;
                LJI(aVRecommendHashTagResponseQh);
                return;
            }
            this.l = true;
            C738400Sr5 c738400Sr5 = this.p;
            if (c738400Sr5 != null) {
                c738400Sr5.LJFF = 2;
            }
            LLIIIILZ();
            this.i.bb(c738400Sr5);
            return;
        }
        this.l = false;
        this.j.LIZ(str, "challenge_create");
    }

    @Override // X.InterfaceC1333920khv
    public final void Bb(AVSearchChallengeList aVSearchChallengeList) {
        List<C0U4G> items;
        InterfaceC770170U2y interfaceC770170U2y;
        if (this.l) {
            return;
        }
        ViewGroup viewGroup = this.a;
        if (viewGroup != null && !viewGroup.isShown()) {
            LIZIZ();
            return;
        }
        if (aVSearchChallengeList != null) {
            final String keyword = aVSearchChallengeList.getKeyword();
            final LogPbBean logPbBean = aVSearchChallengeList.logPb;
            CreativeMonitorExperiment.LJII("search_tag", new Function1() { // from class: X.0GkA
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    String str = keyword;
                    LogPbBean logPbBean2 = logPbBean;
                    EventMapBuilder eventMapBuilder = (EventMapBuilder) obj;
                    String json = "";
                    if (str == null) {
                        str = "";
                    }
                    eventMapBuilder.appendParam("search_keyword", str);
                    if (logPbBean2 != null) {
                        json = GsonProtectorUtils.toJson(C2317371Fga.LIZIZ, logPbBean2);
                    }
                    eventMapBuilder.appendParam("log_pb", json);
                    return null;
                }
            });
            items = aVSearchChallengeList.getItems();
        } else {
            items = null;
        }
        this.n.clear();
        if (!this.k || Lists.isEmpty(items) || (aVSearchChallengeList != null && aVSearchChallengeList.isDisabled())) {
            this.f.setVisibility(0);
            this.b.setVisibility(8);
            this.f.showEmpty();
            LIZIZ();
        } else {
            HashTagMobHelper hashTagMobHelper = this.r;
            if (hashTagMobHelper != null) {
                hashTagMobHelper.b = aVSearchChallengeList.logPb;
                hashTagMobHelper.d = aVSearchChallengeList.getKeyword();
                this.r.c = aVSearchChallengeList.recommendWordMob;
            }
            this.f2315m.g = aVSearchChallengeList.getKeyword();
            ArrayList arrayList = new ArrayList(items.size());
            for (int i = 0; i < items.size(); i++) {
                arrayList.add(C0U4F.LIZ(items.get(i), false));
            }
            HashTagDataHandler.LIZ(arrayList);
            this.n.addAll(arrayList);
            this.r.il1(Integer.valueOf(this.n.size()));
            this.f.reset();
            this.f.setVisibility(8);
            this.b.setVisibility(0);
            if (this.c.getVisibility() != 0 && (interfaceC770170U2y = this.u) != null) {
                interfaceC770170U2y.LIZ();
            }
            this.c.setVisibility(0);
            this.d.setVisibility(8);
        }
        this.f2315m.notifyDataSetChanged();
        this.b.scrollToPosition(0);
    }

    public final void LIZLLL(Fragment fragment, C738400Sr5 c738400Sr5) {
        this.p = c738400Sr5;
        c738400Sr5.LJFF = 1;
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HashTag setup# enable=");
        sb.append(true);
        sb.append(" uploadPath=");
        sb.append(c738400Sr5.LIZLLL);
        C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
        ((C770080U2p) ViewModelProviders.of(fragment).get(C770080U2p.class)).a.observe(fragment, this);
        Context context = fragment.getContext();
        if (context instanceof FragmentActivity) {
            FragmentActivity fragmentActivity = (FragmentActivity) context;
            HashTagMobHelper hashTagMobHelper = (HashTagMobHelper) C0R63.LIZ(this.c, fragmentActivity, null).get(HashTagMobHelper.class);
            this.r = hashTagMobHelper;
            hashTagMobHelper.a = this.s;
            hashTagMobHelper.f = this.n;
            Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
            AbstractC770040U2l abstractC770040U2l = (AbstractC770040U2l) C0R63.LIZIZ(fragment, fragmentActivity, null).get(C770030U2k.class);
            this.q = abstractC770040U2l;
            abstractC770040U2l.a = new InterfaceC770140U2v() { // from class: X.0U2i
                @Override // X.InterfaceC770140U2v
                public final void request(String str) {
                    C769960U2d c769960U2d = this.LIZ;
                    C738400Sr5 c738400Sr52 = c769960U2d.p;
                    if (c738400Sr52 != null) {
                        c738400Sr52.LJI = C738390Sr4.LIZ(c769960U2d.s, str, "");
                        c769960U2d.LLIIIILZ();
                        c769960U2d.i.bb(c738400Sr52);
                    }
                }
            };
            this.r.e = abstractC770040U2l;
        }
        if (this.b != null) {
            this.f2315m = new C0U4D(context, null, fragment, this.n, this, this.x, this.s);
            this.b.setLayoutManager(new LinearLayoutManager(context));
            this.b.setAdapter(this.f2315m);
        }
        if (this.f != null) {
            DmtDefaultView dmtDefaultView = new DmtDefaultView(context, null);
            DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(context);
            builder.desc(R.string.__res_0x7f116154);
            dmtDefaultView.setStatus(builder.build());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtDefaultView, new ACListenerS55S0100000_18(this, 10));
            DmtStatusView dmtStatusView = this.f;
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(context);
            builderCreateDefaultBuilder.LIZIZ("  ", context.getString(R.string.__res_0x7f116330));
            builderCreateDefaultBuilder.setErrorView(dmtDefaultView);
            dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        }
        this.i = C2317371Fga.LIZLLL.LIZ(fragment);
        this.j = C2317371Fga.LIZLLL.LIZIZ(this);
        this.g.LJIIZILJ();
        HashTagMentionEditText hashTagMentionEditText = this.g.LIZIZ;
        this.v = hashTagMentionEditText;
        hashTagMentionEditText.addTextChangedListener(new TextWatcher() { // from class: X.0U2e
            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                C769960U2d c769960U2d = this.a;
                if (c769960U2d.k) {
                    if (c769960U2d.h.endsWith("#")) {
                        this.a.LJFF("");
                        return;
                    }
                    int iLastIndexOf = this.a.h.lastIndexOf(35);
                    C769960U2d c769960U2d2 = this.a;
                    String str = c769960U2d2.h;
                    c769960U2d2.LJFF(str.substring(iLastIndexOf + 1, str.length()));
                    return;
                }
                c769960U2d.LIZ();
                this.a.getClass();
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                ArrayList<TextExtraStruct> starAtlasExtraList;
                if (i3 <= 0 && (starAtlasExtraList = this.a.v.getStarAtlasExtraList()) != null) {
                    Iterator<TextExtraStruct> it = starAtlasExtraList.iterator();
                    while (it.hasNext()) {
                        if (i == it.next().getEnd() && this.a.v.getText() != null) {
                            this.a.v.getText().insert(i, " ");
                        }
                    }
                }
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                boolean z;
                HashTagMobHelper hashTagMobHelper2;
                String str;
                Editable text = this.a.v.getText();
                if (text != null) {
                    this.a.h = text.toString();
                } else {
                    this.a.h = "";
                }
                C769960U2d c769960U2d = this.a;
                AbstractC770040U2l abstractC770040U2l2 = c769960U2d.q;
                if (abstractC770040U2l2 != null) {
                    String value = c769960U2d.h;
                    Intrinsics.checkNotNullParameter(value, "value");
                    abstractC770040U2l2.b = value;
                    int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) value, '#', 0, false, 6, (Object) null);
                    if (iLastIndexOf$default != -1) {
                        String strSubstring = value.substring(0, iLastIndexOf$default);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        abstractC770040U2l2.c = StringsKt__StringsKt.trimEnd(strSubstring, '#');
                    }
                }
                if (text.length() >= this.a.g.LJIIIZ) {
                    z = true;
                } else {
                    z = false;
                }
                if (C763440TqN.LIZ(this.a.h) && !z) {
                    this.a.k = true;
                } else if (this.a.h.endsWith("#") && !z) {
                    C769960U2d c769960U2d2 = this.a;
                    c769960U2d2.k = true;
                    if (i3 == 0) {
                        str = "clear_to_sharp";
                    } else {
                        str = "input_sharp";
                    }
                    HashTagMobHelper hashTagMobHelper3 = c769960U2d2.r;
                    if (hashTagMobHelper3 != null) {
                        hashTagMobHelper3.gl1(str);
                    }
                } else {
                    C769960U2d c769960U2d3 = this.a;
                    if (c769960U2d3.k && !c769960U2d3.h.isEmpty() && (hashTagMobHelper2 = this.a.r) != null) {
                        hashTagMobHelper2.fl1();
                    }
                    C769960U2d c769960U2d4 = this.a;
                    c769960U2d4.k = false;
                    c769960U2d4.LIZ();
                }
                ArrayList<TextExtraStruct> starAtlasExtraList = this.a.v.getStarAtlasExtraList();
                if (starAtlasExtraList != null) {
                    Iterator<TextExtraStruct> it = starAtlasExtraList.iterator();
                    while (it.hasNext()) {
                        if (i == it.next().getEnd() && this.a.v.getText() != null) {
                            this.a.k = false;
                        }
                    }
                }
            }
        });
        C738400Sr5 c738400Sr52 = this.p;
        LLIIIILZ();
        this.i.bb(c738400Sr52);
    }

    public C769960U2d(VideoPublishEditModel videoPublishEditModel, String str, TitleModule titleModule, View view, InterfaceC766420TvB interfaceC766420TvB, boolean z, InterfaceC766410TvA interfaceC766410TvA) {
        this.y = videoPublishEditModel;
        String creationId = videoPublishEditModel.getEditContextModel().getCreationId();
        this.s = creationId;
        this.g = titleModule;
        this.a = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kik);
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kig);
        this.b = recyclerView;
        this.c = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kim);
        this.d = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a_x_res_0x7f0a0c61);
        this.e = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._47_res_0x7f0a0532);
        this.f = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uje);
        if (!"enter_from_update".equals(str)) {
            this.f2316t = new HorizontalHashTagListModule(new C770060U2n(view, this, creationId, interfaceC766420TvB, videoPublishEditModel, z, interfaceC766410TvA));
        } else {
            this.f2316t = new FakeHorizontalHashTagListModule(new C770060U2n(view, this, creationId, interfaceC766420TvB, videoPublishEditModel, z, interfaceC766410TvA));
        }
        FakeHorizontalHashTagListModule fakeHorizontalHashTagListModule = this.f2316t;
        if (fakeHorizontalHashTagListModule instanceof FakeHorizontalHashTagListModule) {
            fakeHorizontalHashTagListModule.LJI = new AObjectS498S0100000_18(titleModule, 6);
            fakeHorizontalHashTagListModule.LJFF = new AObjectS498S0100000_18(titleModule, 7);
        }
        this.x = videoPublishEditModel.getEditReportModel();
        recyclerView.addOnScrollListener(new ASListenerS10S0100000_18(this, 0));
        if (FixCameraPerformanceStatistic.LIZ()) {
            recyclerView.addOnScrollListener(C2311141FRt.LIZIZ("publish_recommend_hash_tag", "scroll-changed", "scroll-stop", new AObjectS498S0100000_18(this, 8), null));
        }
    }
}
