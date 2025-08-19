package com.bytedance.android.live.profile.ui.component.descriptioncomponent;

import X.C05UK;
import X.C0A4A;
import X.C0BJ4;
import X.C0BJ6;
import X.C0BJ7;
import X.C0XF0;
import X.C1637570sbg;
import X.C849740XEz;
import X.C945080aal;
import X.C954840aqV;
import X.C955080aqt;
import X.InterfaceC954800aqR;
import X.InterfaceC954850aqW;
import X.InterfaceC955240ar9;
import Y.AConsumerS109S0100000_22;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.GroupLiveBanner;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.base.model.user.ProfileBusinessArea;
import com.bytedance.android.live.base.model.user.ProfileOpenArea;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.profile.ui.base.ComponentType;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS495S0200000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ProfileGroupLiveMemberComponent implements InterfaceC955240ar9, C0BJ7 {
    public final InterfaceC954850aqW LIZ;
    public C849740XEz LIZIZ;
    public List<C0BJ6> LIZJ;
    public View LIZLLL;
    public RecyclerView LJ;
    public TextView LJFF;
    public Disposable LJI;
    public final C05UK LJII;
    public final C05UK LJIIIIZZ;
    public final Set<String> LJIIIZ;

    @Override // X.InterfaceC955240ar9
    public final boolean LIZIZ() {
        return true;
    }

    @Override // X.InterfaceC955240ar9
    public final void LJII(Object obj) {
    }

    @Override // X.InterfaceC955240ar9
    public final ComponentType getComponentType() {
        return ComponentType.GroupLiveMember.INSTANCE;
    }

    @Override // X.InterfaceC955240ar9
    public final void LIZJ() {
        Disposable disposable = this.LJI;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LJIIIZ.clear();
    }

    @Override // X.InterfaceC955240ar9
    public final void LJFF(NewProfileUser user) {
        Intrinsics.checkNotNullParameter(user, "user");
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.05UK] */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.05UK] */
    public ProfileGroupLiveMemberComponent(C954840aqV profileContext) {
        Intrinsics.checkNotNullParameter(profileContext, "profileContext");
        this.LIZ = profileContext;
        final int iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(2) / 2;
        this.LJII = new RecyclerView.ItemDecoration(iLJIIJ) { // from class: X.05UK
            public final int a;

            {
                this.a = iLJIIJ;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                if (parent.getChildAdapterPosition(view) == 0) {
                    outRect.left = this.a;
                } else {
                    if (parent.getChildAdapterPosition(view) == state.getItemCount() - 1) {
                        outRect.right = this.a;
                        return;
                    }
                    int i = this.a;
                    outRect.left = i;
                    outRect.right = i;
                }
            }
        };
        final int iLJIIJ2 = UtilityKotlinExtentionsKt.LJIIJ(5) / 2;
        this.LJIIIIZZ = new RecyclerView.ItemDecoration(iLJIIJ2) { // from class: X.05UK
            public final int a;

            {
                this.a = iLJIIJ2;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                if (parent.getChildAdapterPosition(view) == 0) {
                    outRect.left = this.a;
                } else {
                    if (parent.getChildAdapterPosition(view) == state.getItemCount() - 1) {
                        outRect.right = this.a;
                        return;
                    }
                    int i = this.a;
                    outRect.left = i;
                    outRect.right = i;
                }
            }
        };
        this.LJIIIZ = new LinkedHashSet();
    }

    @Override // X.C0BJ7
    public final void LJI(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        if (this.LJIIIZ.contains(uid)) {
            return;
        }
        this.LIZ.sendLog("livesdk_group_profile_card_member_single", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("group_member_id", uid), TuplesKt.to("event_type", "show")), new Object[0]);
        this.LJIIIZ.add(uid);
    }

    @Override // X.C0BJ7
    public final void LIZ(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        if (uid.length() > 0) {
            UserProfileEvent userProfileEvent = new UserProfileEvent(uid);
            userProfileEvent.setClickUserPosition("profile_group_member");
            userProfileEvent.setSkipExistPanelCheck(true);
            this.LIZ.dismiss();
            RxBus.LIZJ().LIZ(userProfileEvent);
            this.LIZ.sendLog("livesdk_group_profile_card_member_single", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("group_member_id", uid), TuplesKt.to("event_type", "click")), new Object[0]);
        }
    }

    @Override // X.InterfaceC955240ar9
    public final void LJ(InterfaceC954800aqR interfaceC954800aqR) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        C955080aqt c955080aqt = (C955080aqt) interfaceC954800aqR;
        Context context = c955080aqt.getContext();
        if (context != null) {
            View viewLIZIZ = c955080aqt.LIZIZ(R.layout.__res_0x7f0d4055, true);
            if (viewLIZIZ != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.j_w)) != null) {
                this.LJ = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.j_v);
                this.LJFF = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.j_y);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            this.LIZLLL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context, 0, false);
            C849740XEz c849740XEz = new C849740XEz();
            c849740XEz.LLLLJI(C0BJ6.class, new C0XF0<C0BJ6, C0BJ4>() { // from class: X.0BJ5
                @Override // X.C0XF0
                public final void LJ(RecyclerView.ViewHolder viewHolder) {
                    C0BJ4 holder = (C0BJ4) viewHolder;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    C0BJ6 c0bj6 = holder.a;
                    if (c0bj6 != null) {
                        String str = c0bj6.LIZ;
                        C0BJ7 c0bj7 = c0bj6.LJ;
                        if (str != null && c0bj7 != null) {
                            c0bj7.LJI(str);
                        }
                    }
                }

                @Override // X.C0XF0
                public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                    Intrinsics.checkNotNullParameter(inflater, "inflater");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d4056, parent, false);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                    return new C0BJ4(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                }

                @Override // X.C0XF0
                public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C0BJ6 c0bj6) {
                    C0BJ4 holder = (C0BJ4) viewHolder;
                    C0BJ6 item = c0bj6;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    Intrinsics.checkNotNullParameter(item, "item");
                    holder.getClass();
                    holder.a = item;
                    ImageLoader.LJFF(holder.b, item.LIZIZ);
                    holder.c.setText(item.LIZJ);
                    Integer num = item.LIZLLL;
                    if (num != null && num.intValue() != 0) {
                        holder.c.setTextColor(num.intValue());
                    }
                }
            });
            this.LIZIZ = c849740XEz;
            RecyclerView recyclerView = this.LJ;
            if (recyclerView != null) {
                recyclerView.setLayoutManager(linearLayoutManager);
                recyclerView.setAdapter(this.LIZIZ);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0006  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJIIIZ(X.C0A4A r6) {
        /*
            r5 = this;
            if (r6 == 0) goto L6
            java.lang.String r0 = r6.e     // Catch: java.lang.Throwable -> L14
            if (r0 != 0) goto L8
        L6:
            java.lang.String r0 = "#161823"
        L8:
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r0)     // Catch: java.lang.Throwable -> L14
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L14
            kotlin.Result.m1866constructorimpl(r2)     // Catch: java.lang.Throwable -> L14
            goto L27
        L14:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.l.pr.ui.com3.des1.ProfileGroupLiveMemberComponent"
            java.lang.String r0 = "parseMemberNameColor"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r2 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r2)
        L27:
            boolean r1 = kotlin.Result.m1872isFailureimpl(r2)
            r0 = 0
            if (r1 == 0) goto L2f
            r2 = r0
        L2f:
            java.lang.Integer r2 = (java.lang.Integer) r2
            if (r2 == 0) goto L38
            int r0 = r2.intValue()
            return r0
        L38:
            android.view.View r0 = r5.LIZLLL
            if (r0 == 0) goto L5a
            android.content.Context r0 = r0.getContext()
            if (r0 == 0) goto L5a
            android.content.res.Resources r1 = r0.getResources()
            if (r1 == 0) goto L5a
            r0 = 2131107153(0x7f061d51, float:1.7826877E38)
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(r1, r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            if (r0 == 0) goto L5a
            int r0 = r0.intValue()
            return r0
        L5a:
            r0 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.profile.ui.component.descriptioncomponent.ProfileGroupLiveMemberComponent.LJIIIZ(X.0A4A):int");
    }

    @Override // X.InterfaceC955240ar9
    public final void LIZLLL(NewProfileUser user) {
        ProfileBusinessArea profileBusinessArea;
        GroupLiveBanner groupLiveBanner;
        C05UK c05uk;
        View view;
        Context context;
        Intrinsics.checkNotNullParameter(user, "user");
        ProfileOpenArea profileOpenArea = user.openArea;
        if (profileOpenArea != null && (profileBusinessArea = profileOpenArea.businessAreaV3) != null && (groupLiveBanner = profileBusinessArea.groupLiveBanner) != null) {
            List<? extends IBaseUser> list = groupLiveBanner.d;
            if (list != null) {
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                for (IBaseUser iBaseUser : list) {
                    C0BJ6 c0bj6 = new C0BJ6();
                    c0bj6.LIZ = iBaseUser.getUserId();
                    c0bj6.LIZIZ = iBaseUser.getAvatarThumb();
                    c0bj6.LIZJ = iBaseUser.getRealNickName();
                    c0bj6.LIZLLL = Integer.valueOf(LJIIIZ(groupLiveBanner.b));
                    c0bj6.LJ = this;
                    arrayList.add(c0bj6);
                }
                View view2 = this.LIZLLL;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                LJIIJ(groupLiveBanner.b);
                String string = groupLiveBanner.c;
                if (string == null && ((view = this.LIZLLL) == null || (context = view.getContext()) == null || (string = context.getString(R.string.__res_0x7f119990)) == null)) {
                    string = "";
                }
                LJIIJJI(string, groupLiveBanner.b);
                List<C0BJ6> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
                C849740XEz c849740XEz = this.LIZIZ;
                if (c849740XEz != null) {
                    c849740XEz.a = mutableList;
                }
                this.LIZJ = mutableList;
                if (c849740XEz != null) {
                    c849740XEz.notifyItemRangeInserted(0, arrayList.size());
                }
                RecyclerView recyclerView = this.LJ;
                if (recyclerView != null) {
                    if (arrayList.size() > 5) {
                        c05uk = this.LJII;
                    } else {
                        c05uk = this.LJIIIIZZ;
                    }
                    recyclerView.addItemDecoration(c05uk);
                }
                RecyclerView recyclerView2 = this.LJ;
                if (recyclerView2 != null) {
                    recyclerView2.invalidateItemDecorations();
                    if (Unit.INSTANCE != null) {
                        return;
                    }
                }
            }
            View view3 = this.LIZLLL;
            if (view3 != null) {
                view3.setVisibility(8);
                return;
            }
            return;
        }
        View view4 = this.LIZLLL;
        if (view4 != null) {
            view4.setVisibility(8);
        }
    }

    public final void LJIIJ(C0A4A c0a4a) {
        View view;
        GradientDrawable gradientDrawable;
        if (c0a4a == null || (view = this.LIZLLL) == null) {
            return;
        }
        try {
            Drawable background = view.getBackground();
            if ((background instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) background) != null) {
                gradientDrawable.mutate();
                List<String> list = c0a4a.b;
                if (list != null) {
                    gradientDrawable.setGradientType(0);
                    gradientDrawable.setOrientation(GradientDrawable.Orientation.TL_BR);
                    int size = list.size();
                    if (size != 2) {
                        if (size == 3) {
                            if (Build.VERSION.SDK_INT >= 29) {
                                gradientDrawable.setColors(new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(list.get(0)), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(list.get(1)), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(list.get(2))}, new float[]{0.0f, 0.5f, 1.0f});
                            } else {
                                gradientDrawable.setColors(new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(list.get(0)), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(list.get(1)), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(list.get(2))});
                            }
                        }
                    } else {
                        gradientDrawable.setColors(new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(list.get(0)), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(list.get(1))});
                    }
                }
                String str = c0a4a.c;
                if (str != null && str.length() != 0) {
                    gradientDrawable.setStroke((int) UtilityKotlinExtentionsKt.LJIIIZ(0.5f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(c0a4a.c));
                }
                View view2 = this.LIZLLL;
                if (view2 != null) {
                    view2.setBackground(gradientDrawable);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.pr.ui.com3.des1.ProfileGroupLiveMemberComponent", "renba", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ProfileGroupLiveMemberComponent renderBackground error: ");
            sb.append(e.getMessage());
            ALogger.e("ProfileGroupLiveMember", StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC955240ar9
    public final void LJIIIIZZ(NewProfileUser newUser) {
        ProfileBusinessArea profileBusinessArea;
        GroupLiveBanner groupLiveBanner;
        C05UK c05uk;
        RecyclerView recyclerView;
        View view;
        Context context;
        Intrinsics.checkNotNullParameter(newUser, "newUser");
        ProfileOpenArea profileOpenArea = newUser.openArea;
        if (profileOpenArea != null && (profileBusinessArea = profileOpenArea.businessAreaV3) != null && (groupLiveBanner = profileBusinessArea.groupLiveBanner) != null) {
            List<? extends IBaseUser> list = groupLiveBanner.d;
            if (list != null) {
                final ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                for (IBaseUser iBaseUser : list) {
                    C0BJ6 c0bj6 = new C0BJ6();
                    c0bj6.LIZ = iBaseUser.getUserId();
                    c0bj6.LIZIZ = iBaseUser.getAvatarThumb();
                    c0bj6.LIZJ = iBaseUser.getRealNickName();
                    c0bj6.LIZLLL = Integer.valueOf(LJIIIZ(groupLiveBanner.b));
                    c0bj6.LJ = this;
                    arrayList.add(c0bj6);
                }
                View view2 = this.LIZLLL;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                LJIIJ(groupLiveBanner.b);
                String string = groupLiveBanner.c;
                C05UK c05uk2 = null;
                if (string == null && ((view = this.LIZLLL) == null || (context = view.getContext()) == null || (string = context.getString(R.string.__res_0x7f119990)) == null)) {
                    string = "";
                }
                LJIIJJI(string, groupLiveBanner.b);
                List<C0BJ6> list2 = this.LIZJ;
                if (list2 != null) {
                    if (list2.size() > 5) {
                        c05uk2 = this.LJII;
                    } else {
                        c05uk2 = this.LJIIIIZZ;
                    }
                }
                if (arrayList.size() > 5) {
                    c05uk = this.LJII;
                } else {
                    c05uk = this.LJIIIIZZ;
                }
                if (!Intrinsics.areEqual(c05uk2, c05uk)) {
                    if (c05uk2 != null && (recyclerView = this.LJ) != null) {
                        recyclerView.removeItemDecoration(c05uk2);
                    }
                    RecyclerView recyclerView2 = this.LJ;
                    if (recyclerView2 != null) {
                        recyclerView2.addItemDecoration(c05uk);
                    }
                    RecyclerView recyclerView3 = this.LJ;
                    if (recyclerView3 != null) {
                        recyclerView3.invalidateItemDecorations();
                    }
                }
                Disposable disposable = this.LJI;
                if (disposable != null) {
                    disposable.dispose();
                }
                final List<C0BJ6> list3 = this.LIZJ;
                Observable observableJust = Observable.just(DiffUtil.calculateDiff(new DiffUtil.Callback(list3, arrayList) { // from class: X.0BJ8
                    public final List<C0BJ6> a;
                    public final List<C0BJ6> b;

                    @Override // androidx.recyclerview.widget.DiffUtil.Callback
                    public final int getNewListSize() {
                        return this.b.size();
                    }

                    @Override // androidx.recyclerview.widget.DiffUtil.Callback
                    public final int getOldListSize() {
                        List<C0BJ6> list4 = this.a;
                        if (list4 != null) {
                            return list4.size();
                        }
                        return 0;
                    }

                    {
                        Intrinsics.checkNotNullParameter(arrayList, "newList");
                        this.a = list3;
                        this.b = arrayList;
                    }

                    @Override // androidx.recyclerview.widget.DiffUtil.Callback
                    public final boolean areItemsTheSame(int i, int i2) {
                        String str;
                        C0BJ6 c0bj62;
                        List<C0BJ6> list4 = this.a;
                        if (list4 != null && (c0bj62 = list4.get(i)) != null) {
                            str = c0bj62.LIZ;
                        } else {
                            str = null;
                        }
                        return Intrinsics.areEqual(str, this.b.get(i2).LIZ);
                    }

                    @Override // androidx.recyclerview.widget.DiffUtil.Callback
                    public final boolean areContentsTheSame(int i, int i2) {
                        String uri;
                        String uri2;
                        String str;
                        C0BJ6 c0bj62;
                        C0BJ6 c0bj63;
                        C0BJ6 c0bj64;
                        IImageModel iImageModel;
                        List<C0BJ6> list4 = this.a;
                        Integer num = null;
                        if (list4 != null && (c0bj64 = list4.get(i)) != null && (iImageModel = c0bj64.LIZIZ) != null) {
                            uri = iImageModel.getUri();
                        } else {
                            uri = null;
                        }
                        IImageModel iImageModel2 = this.b.get(i2).LIZIZ;
                        if (iImageModel2 != null) {
                            uri2 = iImageModel2.getUri();
                        } else {
                            uri2 = null;
                        }
                        if (Intrinsics.areEqual(uri, uri2)) {
                            List<C0BJ6> list5 = this.a;
                            if (list5 != null && (c0bj63 = list5.get(i)) != null) {
                                str = c0bj63.LIZJ;
                            } else {
                                str = null;
                            }
                            if (Intrinsics.areEqual(str, this.b.get(i2).LIZJ)) {
                                List<C0BJ6> list6 = this.a;
                                if (list6 != null && (c0bj62 = list6.get(i)) != null) {
                                    num = c0bj62.LIZLLL;
                                }
                                if (Intrinsics.areEqual(num, this.b.get(i2).LIZLLL)) {
                                    return true;
                                }
                                return false;
                            }
                            return false;
                        }
                        return false;
                    }
                }));
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                this.LJI = observableJust.compose(new C945080aal()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS495S0200000_22(this, (ProfileGroupLiveMemberComponent) arrayList, (List<C0BJ6>) 30), 32), new AConsumerS109S0100000_22((Function1) AFLambdaS377S0000000_19.get$arr$(55), 32));
                return;
            }
            View view3 = this.LIZLLL;
            if (view3 != null) {
                view3.setVisibility(8);
                return;
            }
            return;
        }
        View view4 = this.LIZLLL;
        if (view4 != null) {
            view4.setVisibility(8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI(java.lang.String r7, X.C0A4A r8) {
        /*
            r6 = this;
            android.widget.TextView r5 = r6.LJFF
            if (r5 == 0) goto L40
            r5.setText(r7)
            if (r8 == 0) goto Ld
            java.lang.String r0 = r8.d     // Catch: java.lang.Throwable -> L1b
            if (r0 != 0) goto Lf
        Ld:
            java.lang.String r0 = "#161823"
        Lf:
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r0)     // Catch: java.lang.Throwable -> L1b
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L1b
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L1b
            goto L2e
        L1b:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.l.pr.ui.com3.des1.ProfileGroupLiveMemberComponent"
            java.lang.String r2 = "renderTitleView"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        L2e:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 == 0) goto L35
            r1 = 0
        L35:
            java.lang.Integer r1 = (java.lang.Integer) r1
            if (r1 == 0) goto L40
            int r0 = r1.intValue()
            r5.setTextColor(r0)
        L40:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.profile.ui.component.descriptioncomponent.ProfileGroupLiveMemberComponent.LJIIJJI(java.lang.String, X.0A4A):void");
    }
}
