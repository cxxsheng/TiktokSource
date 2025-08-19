package X;

import Y.ACListenerS40S0100000_2;
import Y.ACListenerS65S0100000_28;
import Y.AObjectS167S0100000_30;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcastgame.openplatform.feature_panel.base.OpenFeatureIconCallbackFrom;
import com.bytedance.android.live.broadcastgame.openplatform.feature_panel.viewmodel.AbsOpenFeaturePanelViewModel;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.ui.LiveDoubleColorBallAnimationView;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0o4E, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1463070o4E extends C04YA {
    public static final /* synthetic */ int s = 0;
    public TextView c;
    public LiveDoubleColorBallAnimationView d;
    public RecyclerView e;
    public RecyclerView f;
    public LinearLayout g;
    public HSImageView h;
    public TextView j;
    public ImageView k;
    public EditText l;

    /* renamed from: m, reason: collision with root package name */
    public AbsOpenFeaturePanelViewModel f3374m;
    public final long n = 2;
    public Long o;
    public C1463380o4j p;
    public C1462800o3n q;
    public final C849740XEz r;

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/broadcastgame/openplatform/feature_panel/view/in_live/v3/LiveOpenFeatureSearchFragmentV3";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LiveOpenFeatureSearchFragmentV3";
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.05oS] */
    public C1463070o4E() {
        final C849740XEz c849740XEz = new C849740XEz();
        c849740XEz.LLLLJI(String.class, new C1465705hk(new InterfaceC1465805hl() { // from class: X.05oS
            @Override // X.InterfaceC1465805hl
            public final void LIZ(String name) {
                Intrinsics.checkNotNullParameter(name, "name");
                C1463070o4E c1463070o4E = this.LIZ;
                EditText editText = c1463070o4E.l;
                if (editText != null) {
                    editText.setText(name);
                }
                EditText editText2 = c1463070o4E.l;
                if (editText2 != null) {
                    editText2.setSelection(name.length());
                }
                c1463070o4E.uV();
            }

            @Override // X.InterfaceC1465805hl
            public final void LIZIZ(String keyWord) {
                TextView textView;
                Intrinsics.checkNotNullParameter(keyWord, "keyWord");
                List<?> list = c849740XEz.a;
                Intrinsics.checkNotNullExpressionValue(list, "getItems(...)");
                TypeIntrinsics.asMutableCollection(list).remove(keyWord);
                if (c849740XEz.a.size() < 1 && (textView = this.LIZ.c) != null) {
                    UtilityKotlinExtentionsKt.LJIJI(textView);
                }
                c849740XEz.notifyDataSetChanged();
            }
        }));
        this.r = c849740XEz;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Window window;
        super.onDestroyView();
        Context context = getContext();
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
        }
        C1321640kO7.LIZ(context, viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
    }

    public final void uV() {
        Editable text;
        InterfaceC1162204Zt<String> interfaceC1162204ZtRl1;
        InterfaceC1463110o4I interfaceC1463110o4ICl1;
        EditText editText = this.l;
        List<C1462500o3J> list = null;
        if (editText != null) {
            text = editText.getText();
        } else {
            text = null;
        }
        String string = StringsKt__StringsKt.trim((CharSequence) String.valueOf(text)).toString();
        if (!TextUtils.isEmpty(string)) {
            vV(false);
            TextView textView = this.c;
            if (textView != null) {
                textView.setVisibility(8);
            }
            C1321640kO7.LIZ(getContext(), this.l);
            LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView = this.d;
            if (liveDoubleColorBallAnimationView != null) {
                UtilityKotlinExtentionsKt.LJIL(liveDoubleColorBallAnimationView);
            }
            AbsOpenFeaturePanelViewModel absOpenFeaturePanelViewModel = this.f3374m;
            if (absOpenFeaturePanelViewModel != null && (interfaceC1463110o4ICl1 = absOpenFeaturePanelViewModel.cl1()) != null) {
                long j = this.n;
                Long l = this.o;
                C1463380o4j c1463380o4j = this.p;
                if (c1463380o4j != null) {
                    list = c1463380o4j.LIZIZ;
                }
                interfaceC1463110o4ICl1.LJIIIIZZ(j, l, string, list);
            }
            C1462970o44.P.getClass();
            C1462970o44 c1462970o44LIZ = C1929407aL.LIZ();
            if (c1462970o44LIZ != null && (interfaceC1162204ZtRl1 = c1462970o44LIZ.rl1()) != null) {
                interfaceC1162204ZtRl1.setValue(string);
            }
        }
    }

    public final void vV(boolean z) {
        RecyclerView.Adapter adapter;
        if (z) {
            RecyclerView recyclerView = this.e;
            if (recyclerView != null && (adapter = recyclerView.getAdapter()) != null) {
                adapter.notifyDataSetChanged();
            }
            RecyclerView recyclerView2 = this.e;
            if (recyclerView2 != null) {
                UtilityKotlinExtentionsKt.LJIL(recyclerView2);
                return;
            }
            return;
        }
        RecyclerView recyclerView3 = this.e;
        if (recyclerView3 == null) {
            return;
        }
        UtilityKotlinExtentionsKt.LJIJI(recyclerView3);
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        InterfaceC1162204Zt<Room> room;
        Room value;
        super.onCreate(bundle);
        Long lValueOf = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
            lValueOf = Long.valueOf(value.getRoomId());
        }
        this.o = lValueOf;
        this.f3374m = C1463100o4H.LIZ(this);
    }

    public final void wV(List<C1462500o3J> list) {
        Editable text;
        EditText editText = this.l;
        if (editText != null) {
            text = editText.getText();
        } else {
            text = null;
        }
        if (String.valueOf(text).length() == 0) {
            return;
        }
        if (list != null && !list.isEmpty()) {
            LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView = this.d;
            if (liveDoubleColorBallAnimationView != null) {
                UtilityKotlinExtentionsKt.LJIJI(liveDoubleColorBallAnimationView);
            }
            this.r.notifyDataSetChanged();
            RecyclerView recyclerView = this.f;
            if (recyclerView != null) {
                UtilityKotlinExtentionsKt.LJIL(recyclerView);
            }
            LinearLayout linearLayout = this.g;
            if (linearLayout != null) {
                UtilityKotlinExtentionsKt.LJIJI(linearLayout);
            }
            C1462800o3n c1462800o3n = this.q;
            if (c1462800o3n != null) {
                c1462800o3n.setData(list);
                return;
            }
            return;
        }
        LinearLayout linearLayout2 = this.g;
        if (linearLayout2 != null) {
            UtilityKotlinExtentionsKt.LJIL(linearLayout2);
        }
        LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView2 = this.d;
        if (liveDoubleColorBallAnimationView2 != null) {
            UtilityKotlinExtentionsKt.LJIJI(liveDoubleColorBallAnimationView2);
        }
        RecyclerView recyclerView2 = this.f;
        if (recyclerView2 == null) {
            return;
        }
        UtilityKotlinExtentionsKt.LJIJI(recyclerView2);
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        InterfaceC1463240o4V interfaceC1463240o4VYk1;
        List<?> listEmptyList;
        ViewGroup.LayoutParams layoutParams;
        RecyclerView recyclerView;
        RecyclerView.Adapter adapter;
        LinearLayout.LayoutParams layoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        C1463380o4j c1463380o4j;
        NextLiveData<C1463150o4M> nextLiveData;
        NextLiveData<C1463150o4M> nextLiveData2;
        C1463150o4M value;
        List<C1463380o4j> list;
        Object next;
        NextLiveData<List<C1462500o3J>> nextLiveData3;
        InterfaceC1463110o4I interfaceC1463110o4ICl1;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dux);
        this.d = (LiveDoubleColorBallAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.loading_view);
        this.e = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vqm);
        this.f = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vqn);
        this.g = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.w8g);
        this.h = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xfh);
        this.j = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c2o);
        this.k = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.du__res_0x7f0a1d2c);
        this.l = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.w8e);
        AbsOpenFeaturePanelViewModel absOpenFeaturePanelViewModel = this.f3374m;
        ViewGroup.LayoutParams layoutParams3 = null;
        if (absOpenFeaturePanelViewModel != null) {
            interfaceC1463240o4VYk1 = absOpenFeaturePanelViewModel.Yk1();
        } else {
            interfaceC1463240o4VYk1 = null;
        }
        if (!(interfaceC1463240o4VYk1 instanceof InterfaceC1462830o3q)) {
            interfaceC1463240o4VYk1 = null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C1462670o3a(interfaceC1463240o4VYk1, OpenFeatureIconCallbackFrom.TAB_LIST));
        arrayList.add(new C1462680o3b(interfaceC1463240o4VYk1, OpenFeatureIconCallbackFrom.SEARCH, AFLambdaS388S0000000_30.get$arr$(139)));
        this.q = new C1462800o3n(null, CollectionsKt__CollectionsKt.emptyList(), arrayList);
        C849740XEz c849740XEz = this.r;
        AbsOpenFeaturePanelViewModel absOpenFeaturePanelViewModel2 = this.f3374m;
        if (absOpenFeaturePanelViewModel2 == null || (interfaceC1463110o4ICl1 = absOpenFeaturePanelViewModel2.cl1()) == null || (listEmptyList = interfaceC1463110o4ICl1.LIZ()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        c849740XEz.a = listEmptyList;
        AbsOpenFeaturePanelViewModel absOpenFeaturePanelViewModel3 = this.f3374m;
        if (absOpenFeaturePanelViewModel3 != null && (nextLiveData3 = absOpenFeaturePanelViewModel3.s) != null) {
            nextLiveData3.observe(this, new AObjectS167S0100000_30(this, 48));
        }
        if (C1424180n3V.LIZ.getValue().LJFF()) {
            AbsOpenFeaturePanelViewModel absOpenFeaturePanelViewModel4 = this.f3374m;
            if (absOpenFeaturePanelViewModel4 != null && (nextLiveData2 = absOpenFeaturePanelViewModel4.l) != null && (value = nextLiveData2.getValue()) != null && (list = value.LIZJ) != null) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((C1463380o4j) next).LIZ == 6) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                c1463380o4j = (C1463380o4j) next;
            } else {
                c1463380o4j = null;
            }
            this.p = c1463380o4j;
            AbsOpenFeaturePanelViewModel absOpenFeaturePanelViewModel5 = this.f3374m;
            if (absOpenFeaturePanelViewModel5 != null && (nextLiveData = absOpenFeaturePanelViewModel5.l) != null) {
                nextLiveData.observe(this, new C1303704wi(new ALambdaS914S0100000_30(this, 694)));
            }
        }
        LinearLayout linearLayout = this.g;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        RecyclerView recyclerView2 = this.f;
        if (recyclerView2 != null) {
            recyclerView2.setVisibility(8);
        }
        LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView = this.d;
        if (liveDoubleColorBallAnimationView != null) {
            UtilityKotlinExtentionsKt.LJIJI(liveDoubleColorBallAnimationView);
        }
        LinearLayout linearLayout2 = this.g;
        if (linearLayout2 != null) {
            layoutParams = linearLayout2.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.topMargin = C1621630sBy.LIZJ(114.0f);
        }
        HSImageView hSImageView = this.h;
        if (hSImageView != null) {
            layoutParams3 = hSImageView.getLayoutParams();
        }
        if ((layoutParams3 instanceof LinearLayout.LayoutParams) && (layoutParams2 = (LinearLayout.LayoutParams) layoutParams3) != null) {
            layoutParams2.width = C1621630sBy.LIZJ(180.0f);
            layoutParams2.height = C1621630sBy.LIZJ(120.0f);
        }
        ImageLoader.LJIIJ(this.h, "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/img_empty_search.png");
        TextView textView = this.j;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS65S0100000_28(this, 4));
        }
        TextView textView2 = this.j;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        EditText editText = this.l;
        if (editText != null) {
            editText.setImeOptions(3);
        }
        EditText editText2 = this.l;
        if (editText2 != null) {
            editText2.setSingleLine(true);
        }
        EditText editText3 = this.l;
        if (editText3 != null) {
            editText3.setInputType(1);
        }
        EditText editText4 = this.l;
        if (editText4 != null) {
            editText4.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.05on
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView3, int i, KeyEvent keyEvent) {
                    if (i != 3 && i != 4 && i != 6 && (keyEvent == null || keyEvent.getAction() != 0 || keyEvent.getKeyCode() != 66)) {
                        return false;
                    }
                    this.a.uV();
                    return true;
                }
            });
        }
        EditText editText5 = this.l;
        if (editText5 != null) {
            editText5.addTextChangedListener(new TextWatcher() { // from class: X.0o4F
                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence s2, int i, int i2, int i3) {
                    Intrinsics.checkNotNullParameter(s2, "s");
                }

                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable s2) {
                    Intrinsics.checkNotNullParameter(s2, "s");
                    if (s2.length() == 0) {
                        ImageView imageView = this.a.k;
                        if (imageView != null) {
                            imageView.setVisibility(4);
                            return;
                        }
                        return;
                    }
                    ImageView imageView2 = this.a.k;
                    if (imageView2 == null) {
                        return;
                    }
                    imageView2.setVisibility(0);
                }

                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence s2, int i, int i2, int i3) {
                    RecyclerView.Adapter adapter2;
                    Intrinsics.checkNotNullParameter(s2, "s");
                    this.a.vV(true);
                    RecyclerView recyclerView3 = this.a.e;
                    if (recyclerView3 != null && (adapter2 = recyclerView3.getAdapter()) != null && adapter2.getItemCount() >= 1) {
                        TextView textView3 = this.a.c;
                        if (textView3 != null) {
                            UtilityKotlinExtentionsKt.LJIL(textView3);
                        }
                    } else {
                        TextView textView4 = this.a.c;
                        if (textView4 != null) {
                            UtilityKotlinExtentionsKt.LJIJI(textView4);
                        }
                    }
                    C1463070o4E c1463070o4E = this.a;
                    LinearLayout linearLayout3 = c1463070o4E.g;
                    if (linearLayout3 != null) {
                        linearLayout3.setVisibility(8);
                    }
                    RecyclerView recyclerView4 = c1463070o4E.f;
                    if (recyclerView4 != null) {
                        recyclerView4.setVisibility(8);
                    }
                    LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView2 = c1463070o4E.d;
                    if (liveDoubleColorBallAnimationView2 != null) {
                        UtilityKotlinExtentionsKt.LJIJI(liveDoubleColorBallAnimationView2);
                    }
                }
            });
        }
        EditText editText6 = this.l;
        if (editText6 != null) {
            editText6.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.0kO6
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view2, boolean z) {
                    Editable text;
                    if (z) {
                        EditText editText7 = this.a.l;
                        if (editText7 != null && (text = editText7.getText()) != null && text.length() == 0) {
                            ImageView imageView = this.a.k;
                            if (imageView != null) {
                                imageView.setVisibility(4);
                                return;
                            }
                            return;
                        }
                        ImageView imageView2 = this.a.k;
                        if (imageView2 == null) {
                            return;
                        }
                        imageView2.setVisibility(0);
                        return;
                    }
                    ImageView imageView3 = this.a.k;
                    if (imageView3 == null) {
                        return;
                    }
                    imageView3.setVisibility(4);
                }
            });
        }
        ImageView imageView = this.k;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 293));
        }
        ImageView imageView2 = this.k;
        if (imageView2 != null) {
            imageView2.setVisibility(4);
        }
        TextView textView3 = this.c;
        if (textView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS40S0100000_2(this, 292));
        }
        RecyclerView recyclerView3 = this.e;
        if (recyclerView3 != null) {
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
            linearLayoutManager.setStackFromEnd(true);
            linearLayoutManager.setReverseLayout(true);
            recyclerView3.setLayoutManager(linearLayoutManager);
        }
        RecyclerView recyclerView4 = this.e;
        if (recyclerView4 != null) {
            recyclerView4.setAdapter(this.r);
        }
        EditText editText7 = this.l;
        if (editText7 != null) {
            editText7.setFocusable(true);
        }
        EditText editText8 = this.l;
        if (editText8 != null) {
            editText8.setFocusableInTouchMode(true);
        }
        EditText editText9 = this.l;
        if (editText9 != null) {
            editText9.requestFocus();
        }
        C1321640kO7.LIZIZ(getContext(), this.l);
        RecyclerView recyclerView5 = this.e;
        if (recyclerView5 != null && recyclerView5.getVisibility() == 0 && (recyclerView = this.e) != null && (adapter = recyclerView.getAdapter()) != null && adapter.getItemCount() >= 1) {
            TextView textView4 = this.c;
            if (textView4 != null) {
                UtilityKotlinExtentionsKt.LJIL(textView4);
            }
        } else {
            TextView textView5 = this.c;
            if (textView5 != null) {
                UtilityKotlinExtentionsKt.LJIJI(textView5);
            }
        }
        RecyclerView recyclerView6 = this.f;
        if (recyclerView6 != null) {
            recyclerView6.setVisibility(8);
        }
        RecyclerView recyclerView7 = this.f;
        if (recyclerView7 != null) {
            recyclerView7.setOverScrollMode(2);
        }
        RecyclerView recyclerView8 = this.f;
        if (recyclerView8 != null) {
            recyclerView8.setLayoutManager(new LinearLayoutManager(getContext()));
        }
        RecyclerView recyclerView9 = this.f;
        if (recyclerView9 != null) {
            recyclerView9.setAdapter(this.q);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3fe4, viewGroup, false);
    }
}
