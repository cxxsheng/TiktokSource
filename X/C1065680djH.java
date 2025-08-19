package X;

import Y.ACListenerS43S0100000_6;
import Y.ACListenerS49S0100000_12;
import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.forms.DuxLineInputView;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.searchbar.DuxSearchBar;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.friends.model.SummonFriendItem;
import com.ss.android.ugc.aweme.friends.model.SummonFriendList;
import com.ss.android.ugc.aweme.interaction.api.mention.IMentionView;
import com.ss.android.ugc.aweme.interaction.api.mention.MentionService;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.views.mention.MentionEditText;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0djH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1065680djH implements IMentionView {
    public final Context a;
    public final ViewGroup b;
    public final FragmentActivity c;
    public final MentionEditText d;
    public View e;
    public DuxSearchBar f;
    public RecyclerView g;
    public boolean h;
    public final C1065650djE i;
    public DuxBasicPanel j;
    public DmtStatusView k;
    public TextView l;

    /* renamed from: m, reason: collision with root package name */
    public final InterfaceC1062900den f2886m;

    @Override // com.ss.android.ugc.aweme.interaction.api.mention.IMentionView
    public final void onSearchKeyChanged(String oldSearchKey, String newSearchKey) {
        Intrinsics.checkNotNullParameter(oldSearchKey, "oldSearchKey");
        Intrinsics.checkNotNullParameter(newSearchKey, "newSearchKey");
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.mention.IMentionView
    public final void onUserListLoadComplete(String keyword, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.mention.IMentionView
    public final void refreshItem(SummonFriendItem summonFriendItem) {
        Intrinsics.checkNotNullParameter(summonFriendItem, "summonFriendItem");
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.mention.IMentionView
    public final void refreshItemByUid(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.mention.IMentionView
    public final void onDestroy() {
        InterfaceC1062900den interfaceC1062900den = this.f2886m;
        if (interfaceC1062900den != null) {
            interfaceC1062900den.onDestroy();
        }
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.mention.IMentionView
    public final void showFooter() {
        this.i.LLLLLLLLLL();
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.mention.IMentionView
    public final void loadDefaultUsers() {
        InterfaceC1062900den interfaceC1062900den = this.f2886m;
        if (interfaceC1062900den != null) {
            interfaceC1062900den.LJIILIIL(false, false);
        }
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.mention.IMentionView
    public final void initView() {
        RecyclerView recyclerView;
        DuxSearchBar duxSearchBar;
        DmtStatusView dmtStatusView;
        DuxLineInputView duxInputView;
        AppCompatEditText editText;
        if (this.e == null) {
            this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d2ba4, this.b, false);
        }
        View view = this.e;
        TextView textView = null;
        if (view != null) {
            recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._5s_res_0x7f0a054b);
        } else {
            recyclerView = null;
        }
        this.g = recyclerView;
        View view2 = this.e;
        if (view2 != null) {
            duxSearchBar = (DuxSearchBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.s25);
        } else {
            duxSearchBar = null;
        }
        this.f = duxSearchBar;
        View view3 = this.e;
        if (view3 != null) {
            dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.uje);
        } else {
            dmtStatusView = null;
        }
        this.k = dmtStatusView;
        View view4 = this.e;
        if (view4 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.o3h);
        }
        this.l = textView;
        DmtStatusView dmtStatusView2 = this.k;
        if (dmtStatusView2 != null) {
            DmtStatusView.Builder builder = new DmtStatusView.Builder(this.a);
            builder.useDefaultLoadingView();
            builder.getClass();
            DmtDefaultStatus.Builder builder2 = new DmtDefaultStatus.Builder(builder.LIZ);
            builder2.title(R.string.__res_0x7f116cc9);
            builder2.desc(R.string.__res_0x7f116cc8);
            builder.setEmptyViewStatus(builder2.build());
            builder.setErrorView(R.drawable.__res_0x7f0840bf, R.string.__res_0x7f116ccc, R.string.__res_0x7f116ccb, R.string.__res_0x7f116cca, new ACListenerS49S0100000_12(this, 49));
            dmtStatusView2.setBuilder(builder);
        }
        DuxSearchBar duxSearchBar2 = this.f;
        if (duxSearchBar2 != null && (duxInputView = duxSearchBar2.getDuxInputView()) != null && (editText = duxInputView.getEditText()) != null) {
            editText.addTextChangedListener(new TextWatcher() { // from class: X.0djI
                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                    C1065680djH c1065680djH = this.a;
                    String strLIZ = c1065680djH.LIZ(true);
                    if (strLIZ != null) {
                        if (TextUtils.isEmpty(strLIZ)) {
                            c1065680djH.loadDefaultUsers();
                            return;
                        }
                        InterfaceC1062900den interfaceC1062900den = c1065680djH.f2886m;
                        if (interfaceC1062900den == null) {
                            return;
                        }
                        interfaceC1062900den.LJFF(strLIZ, false, false);
                    }
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                    RecyclerView.LayoutManager layoutManager;
                    C1065680djH c1065680djH = this.a;
                    if (c1065680djH.i.getItemCount() > 0) {
                        RecyclerView recyclerView2 = c1065680djH.g;
                        if (recyclerView2 != null) {
                            recyclerView2.scrollToPosition(0);
                        }
                        RecyclerView recyclerView3 = c1065680djH.g;
                        if (recyclerView3 != null && (layoutManager = recyclerView3.getLayoutManager()) != null && (layoutManager instanceof LinearLayoutManager)) {
                            ((LinearLayoutManager) layoutManager).scrollToPositionWithOffset(0, 0);
                        }
                    }
                }
            });
        }
        DuxSearchBar duxSearchBar3 = this.f;
        if (duxSearchBar3 != null) {
            duxSearchBar3.setEditOnFocusChange(duxSearchBar3.g);
            duxSearchBar3.hideTextAction();
            DuxSearchBar.Config config = duxSearchBar3.getConfig();
            config.setTextActionClickListener(new ACListenerS43S0100000_6(duxSearchBar3, 558));
            Context context = this.a;
            if (context != null) {
                config.LJFF = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f06103a));
            }
            duxSearchBar3.E1(config);
        }
        RecyclerView recyclerView2 = this.g;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.i);
        }
        RecyclerView recyclerView3 = this.g;
        if (recyclerView3 != null) {
            recyclerView3.setLayoutManager(new LinearLayoutManager(this.a, 1, false));
        }
        this.i.o = new InterfaceC1512505pI() { // from class: X.0L3h
            @Override // X.InterfaceC1512505pI
            public final void loadMore() {
                String strLIZ = this.a.LIZ(true);
                if (strLIZ == null) {
                    strLIZ = "";
                }
                if (TextUtils.isEmpty(strLIZ)) {
                    InterfaceC1062900den interfaceC1062900den = this.a.f2886m;
                    if (interfaceC1062900den != null) {
                        interfaceC1062900den.LJIILIIL(false, true);
                        return;
                    }
                    return;
                }
                InterfaceC1062900den interfaceC1062900den2 = this.a.f2886m;
                if (interfaceC1062900den2 == null) {
                    return;
                }
                interfaceC1062900den2.LJFF(strLIZ, false, true);
            }
        };
        this.d.addTextChangedListener(new TextWatcher() { // from class: X.0djG
            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                if (!this.a.h && !TextUtils.isEmpty(charSequence) && i3 > 0) {
                    Editable editableText = this.a.d.getEditableText();
                    if (editableText == null) {
                        editableText = null;
                    }
                    int selectionStart = this.a.d.getSelectionStart();
                    if (editableText != null && editableText.length() != 0 && selectionStart != 0 && '@' == String.valueOf(charSequence).charAt((i + i3) - 1)) {
                        this.a.getClass();
                        if (AccountProxyService.userService().isLogin()) {
                            this.a.LIZLLL("");
                            this.a.getClass();
                            C1065680djH.LIZIZ("input");
                        }
                    }
                }
            }
        });
    }

    public static void LIZIZ(String enterMethod) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
        eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
        eventMapBuilderNewBuilder.appendParam("event_page", "bio");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_comment_at_bio", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.relation.PanelManager", "com.ss.android.ugc.aweme.profile.relation.PanelManager", "logAtInput", "(Ljava/lang/String;)V", "0");
    }

    public final String LIZ(boolean z) {
        String string;
        DuxLineInputView duxInputView;
        AppCompatEditText editText;
        Editable text;
        DuxSearchBar duxSearchBar = this.f;
        if (duxSearchBar != null && (duxInputView = duxSearchBar.getDuxInputView()) != null && (editText = duxInputView.getEditText()) != null && (text = editText.getText()) != null) {
            string = text.toString();
        } else {
            string = null;
        }
        if (z && string != null) {
            StringsKt__StringsKt.trim((CharSequence) string).toString();
        }
        return string;
    }

    public final void LIZLLL(String title) {
        String string;
        Context context;
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(title, "title");
        if (!TextUtils.isEmpty(title)) {
            TextView textView = this.l;
            if (textView != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("添加\"");
                sb.append(title);
                sb.append('\"');
                textView.setText(StringBuilderCache.release(sb));
            }
        } else {
            TextView textView2 = this.l;
            if (textView2 != null) {
                Context context2 = this.a;
                if (context2 != null) {
                    string = context2.getString(R.string.__res_0x7f117043);
                } else {
                    string = null;
                }
                textView2.setText(string);
            }
        }
        DuxSearchBar duxSearchBar = this.f;
        Intrinsics.checkNotNull(duxSearchBar, "null cannot be cast to non-null type com.bytedance.dux.searchbar.DuxSearchBar");
        duxSearchBar.setText("");
        this.i.clearData();
        InterfaceC1062900den interfaceC1062900den = this.f2886m;
        if (interfaceC1062900den != null) {
            interfaceC1062900den.LJIILIIL(true, false);
        }
        View view = this.e;
        if (view != null && (context = this.a) != null) {
            C831970Wdc c831970Wdc = new C831970Wdc(context, false);
            FragmentActivity fragmentActivity = this.c;
            if (fragmentActivity != null) {
                int screenHeight = (UIUtils.getScreenHeight(this.a) * 3) / 4;
                View view2 = c831970Wdc.LJII;
                if (view2 != null && (layoutParams = view2.getLayoutParams()) != null) {
                    try {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new FrameLayout.LayoutParams(-1, screenHeight - layoutParams.height));
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.rel1.pan30", "span", "java/lang/Throwable", ProfileManager.VERSION);
                        PandaLog.LIZIZ("PanelManager", "layoutParams set error");
                    }
                }
                DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
                builder.header(c831970Wdc);
                builder.content(view);
                builder.isExpandable(false);
                builder.maxPanelHeight(screenHeight, true);
                DuxBasicPanel duxBasicPanelBuild = builder.build();
                this.j = duxBasicPanelBuild;
                if (duxBasicPanelBuild != null) {
                    duxBasicPanelBuild.show(fragmentActivity.getSupportFragmentManager(), "");
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.mention.IMentionView
    public final void showDefaultUserList(SummonFriendList users, boolean z) {
        Intrinsics.checkNotNullParameter(users, "users");
        LIZJ("", users, z);
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.mention.IMentionView
    public final void onUserListLoading(String keyword, boolean z) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        if (z) {
            this.i.showLoadMoreLoading();
            return;
        }
        RecyclerView recyclerView = this.g;
        if (recyclerView != null) {
            recyclerView.setVisibility(4);
        }
        DmtStatusView dmtStatusView = this.k;
        if (dmtStatusView == null) {
            return;
        }
        dmtStatusView.showLoading();
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.mention.IMentionView
    public final void showUserListError(String keyword, int i) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        RecyclerView recyclerView = this.g;
        if (recyclerView != null) {
            recyclerView.setVisibility(4);
        }
        if (i == 2) {
            DmtStatusView dmtStatusView = this.k;
            if (dmtStatusView != null) {
                dmtStatusView.showEmpty();
                return;
            }
            return;
        }
        DmtStatusView dmtStatusView2 = this.k;
        if (dmtStatusView2 == null) {
            return;
        }
        dmtStatusView2.showError();
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.mention.IMentionView
    public final void showSearchUserList(String keyword, SummonFriendList users, boolean z) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(users, "users");
        LIZJ(keyword, users, z);
    }

    public final void LIZJ(String keyword, SummonFriendList users, boolean z) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(users, "users");
        this.i.resetLoadMoreState();
        DmtStatusView dmtStatusView = this.k;
        if (dmtStatusView != null) {
            dmtStatusView.reset();
        }
        RecyclerView recyclerView = this.g;
        if (recyclerView != null) {
            recyclerView.setVisibility(0);
        }
        if (z) {
            this.i.addData(users.getItems());
        } else {
            this.i.setData(users.getItems());
            List<SummonFriendItem> items = users.getItems();
            if (items == null || items.isEmpty()) {
                DmtStatusView dmtStatusView2 = this.k;
                if (dmtStatusView2 != null) {
                    dmtStatusView2.showEmpty();
                }
                RecyclerView recyclerView2 = this.g;
                if (recyclerView2 != null) {
                    recyclerView2.setVisibility(4);
                }
            }
        }
        if (!users.isHasMore()) {
            this.i.LLLLLLLLLL();
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0dj8] */
    public C1065680djH(Context context, ViewGroup viewGroup, FragmentActivity fragmentActivity, MentionEditText editText) {
        Intrinsics.checkNotNullParameter(editText, "editText");
        this.a = context;
        this.b = viewGroup;
        this.c = fragmentActivity;
        this.d = editText;
        this.i = new C1065650djE(new InterfaceC2146508Mi() { // from class: X.0dj8
            /* JADX WARN: Removed duplicated region for block: B:48:0x012c  */
            @Override // X.InterfaceC2146508Mi
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(com.ss.android.ugc.aweme.friends.model.SummonFriendItem r18) {
                /*
                    Method dump skipped, instructions count: 331
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1065590dj8.LIZ(com.ss.android.ugc.aweme.friends.model.SummonFriendItem):void");
            }
        });
        InterfaceC1062900den interfaceC1062900denLIZJ = MentionService.INSTANCE.LIZJ(1, 4, "", this);
        if (interfaceC1062900denLIZJ != null) {
            interfaceC1062900denLIZJ.onCreate();
            interfaceC1062900denLIZJ.LJIILJJIL(false);
        } else {
            interfaceC1062900denLIZJ = null;
        }
        this.f2886m = interfaceC1062900denLIZJ;
    }
}
