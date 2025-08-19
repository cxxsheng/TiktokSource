package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.app.ComponentActivity;
import androidx.core.util.Consumer;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.sight.SightBuilder;
import com.bytedance.ies.uikit.tabhost.FragmentTabHost;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.list.event.CustomEventDispatcherKt;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import dmt.viewpager.DmtViewPager;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dAa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1044170dAa extends C1038850d20 {
    public final InterfaceC1041790d6k g;

    public final C1044210dAe ml1() {
        return C840703Ac.LIZ(this.g.getFragment());
    }

    @Override // com.ss.android.ugc.aweme.arch.logic.StateViewModel
    public final void Yk1() {
        C1044210dAe c1044210dAeMl1 = ml1();
        if (c1044210dAeMl1 != null) {
            c1044210dAeMl1.d = new InterfaceC2377009Cz() { // from class: X.0dAb
                @Override // X.InterfaceC2377009Cz
                public final void LIZ(Set<String> inScreenList) {
                    List<ICommentItem> listEmptyList;
                    Object obj;
                    C1044210dAe c1044210dAeMl12;
                    Object next;
                    String fakeId;
                    InterfaceC1040120d43 interfaceC1040120d43;
                    Comment comment;
                    Intrinsics.checkNotNullParameter(inScreenList, "inScreenList");
                    if (inScreenList.isEmpty()) {
                        return;
                    }
                    for (String str : inScreenList) {
                        InterfaceC1043310d9C interfaceC1043310d9CLIZJ = this.LIZ.g.LIZJ();
                        if (interfaceC1043310d9CLIZJ == null || (listEmptyList = interfaceC1043310d9CLIZJ.im()) == null) {
                            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                        }
                        Intrinsics.checkNotNullParameter(listEmptyList, "<this>");
                        Iterator<T> it = listEmptyList.iterator();
                        do {
                            obj = null;
                            fakeId = null;
                            fakeId = null;
                            fakeId = null;
                            if (!it.hasNext()) {
                                break;
                            }
                            next = it.next();
                            ICommentItem iCommentItem = (ICommentItem) next;
                            if (TextUtils.equals(C1043910dAA.LIZ(iCommentItem), str)) {
                                break;
                            }
                            if ((iCommentItem instanceof InterfaceC1040120d43) && (interfaceC1040120d43 = (InterfaceC1040120d43) iCommentItem) != null && (comment = interfaceC1040120d43.getComment()) != null) {
                                fakeId = comment.getFakeId();
                            }
                        } while (!TextUtils.equals(fakeId, str));
                        obj = next;
                        ICommentItem iCommentItem2 = (ICommentItem) obj;
                        if ((iCommentItem2 instanceof InterfaceC1040120d43) && (c1044210dAeMl12 = this.LIZ.ml1()) != null) {
                            c1044210dAeMl12.al1(((InterfaceC1040120d43) iCommentItem2).getComment());
                        }
                    }
                }
            };
        }
        C1059710dZe.LIZ(this.g.getAdapter(), C1040850d5E.class, new Consumer() { // from class: X.0dAt
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                ICommentItem iCommentItemLIZ;
                InterfaceC1040120d43 interfaceC1040120d43;
                Comment comment;
                ComponentActivity componentActivity;
                C1BGL c1bgl;
                final RecyclerView.ViewHolder viewHolder = ((C1040850d5E) obj).LIZIZ;
                if (viewHolder != null && (iCommentItemLIZ = C1041620d6T.LIZ(viewHolder)) != null && (iCommentItemLIZ instanceof InterfaceC1040120d43) && (comment = (interfaceC1040120d43 = (InterfaceC1040120d43) iCommentItemLIZ).getComment()) != null && comment.getUser() != null) {
                    final C1044170dAa c1044170dAa = this.LIZ;
                    Context context = c1044170dAa.g.getContext();
                    if ((context instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context) != null) {
                        viewHolder.itemView.setTag(R.id.bhu, interfaceC1040120d43.getComment());
                        if (viewHolder.itemView.getTag(R.id.bht) instanceof C1BGL) {
                            Object tag = viewHolder.itemView.getTag(R.id.bht);
                            if ((tag instanceof C1BGL) && (c1bgl = (C1BGL) tag) != null) {
                                c1bgl.LJ("trigger", false, new C1044370dAu(null));
                                return;
                            }
                            return;
                        }
                        SightBuilder sightBuilder = new SightBuilder();
                        sightBuilder.sightActivityState(componentActivity, true, 0L);
                        sightBuilder.canDetect(new C1BFL() { // from class: X.1BDV
                            @Override // X.C1BFL
                            public final C1BE4 LIZ(View ancestor) {
                                Intrinsics.checkNotNullParameter(ancestor, "ancestor");
                                if (ancestor instanceof RecyclerView) {
                                    return new C1BE4(true, true, 4);
                                }
                                if (ancestor instanceof DmtViewPager) {
                                    return new C1BE4(true, true, 4);
                                }
                                if (ancestor instanceof CoordinatorLayout) {
                                    return new C1BE4(true, true, 4);
                                }
                                if (ancestor instanceof FragmentTabHost) {
                                    return new C1BE4(true, true, 4);
                                }
                                return new C1BE4(false, false, 6);
                            }
                        });
                        View itemView = viewHolder.itemView;
                        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                        C1BGL c1bglBuild = sightBuilder.build(itemView);
                        c1bglBuild.LIZIZ(new InterfaceC2206261BGj() { // from class: X.0dAg
                            @Override // X.InterfaceC2206261BGj
                            public final void LIZ(boolean z) {
                                Comment comment2;
                                FragmentActivity fragmentActivity;
                                String cid;
                                String groupId;
                                if (z) {
                                    Object tag2 = viewHolder.itemView.getTag(R.id.bhu);
                                    String enterFrom = null;
                                    if ((tag2 instanceof Comment) && (comment2 = (Comment) tag2) != null) {
                                        VideoCommentPageParam videoCommentPageParamLIZ = c1044170dAa.g.LIZ();
                                        C1044210dAe c1044210dAeMl12 = c1044170dAa.ml1();
                                        if (c1044210dAeMl12 != null) {
                                            c1044210dAeMl12.al1(comment2);
                                        }
                                        Context context2 = c1044170dAa.g.getContext();
                                        if (context2 instanceof FragmentActivity) {
                                            fragmentActivity = (FragmentActivity) context2;
                                        } else {
                                            fragmentActivity = null;
                                        }
                                        C526801uh c526801uhLIZ = C526701ug.LIZ(fragmentActivity);
                                        if (c526801uhLIZ != null) {
                                            if (videoCommentPageParamLIZ != null) {
                                                enterFrom = videoCommentPageParamLIZ.getEnterFrom();
                                            }
                                            String str = "";
                                            if (enterFrom == null) {
                                                enterFrom = "";
                                            }
                                            if (videoCommentPageParamLIZ != null && (groupId = videoCommentPageParamLIZ.getGroupId()) != null) {
                                                str = groupId;
                                            }
                                            if (C1044220dAf.LIZ(comment2)) {
                                                String cid2 = comment2.getCid();
                                                if (cid2 != null) {
                                                    Set<String> linkedHashSet = (Set) ((LinkedHashMap) c526801uhLIZ.a).get(C526801uh.Yk1(enterFrom, str));
                                                    if (linkedHashSet == null) {
                                                        linkedHashSet = new LinkedHashSet<>();
                                                        c526801uhLIZ.a.put(C526801uh.Yk1(enterFrom, str), linkedHashSet);
                                                    }
                                                    linkedHashSet.add(cid2);
                                                    return;
                                                }
                                                return;
                                            }
                                            if (!C1044220dAf.LIZIZ(comment2) || (cid = comment2.getCid()) == null) {
                                                return;
                                            }
                                            Set<String> linkedHashSet2 = (Set) ((LinkedHashMap) c526801uhLIZ.b).get(C526801uh.Yk1(enterFrom, str));
                                            if (linkedHashSet2 == null) {
                                                linkedHashSet2 = new LinkedHashSet<>();
                                                c526801uhLIZ.b.put(C526801uh.Yk1(enterFrom, str), linkedHashSet2);
                                            }
                                            linkedHashSet2.add(cid);
                                        }
                                    }
                                }
                            }
                        });
                        viewHolder.itemView.setTag(R.id.bht, c1bglBuild);
                    }
                }
            }
        });
        C1059710dZe.LIZ(this.g.getAdapter(), C1041750d6g.class, new Consumer() { // from class: X.0dAc
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                C1044210dAe c1044210dAeMl12;
                ICommentItem iCommentItemLIZ;
                String strLIZ;
                RecyclerView.ViewHolder viewHolder = ((C1041750d6g) obj).LIZIZ;
                if (viewHolder != null && (c1044210dAeMl12 = this.LIZ.ml1()) != null && (iCommentItemLIZ = C1041680d6Z.LIZ(viewHolder)) != null && (strLIZ = C1043910dAA.LIZ(iCommentItemLIZ)) != null) {
                    c1044210dAeMl12.c.remove(strLIZ);
                }
            }
        });
        CustomEventDispatcherKt.LIZ(this.g.zd(), C1043390d9K.class, new Consumer() { // from class: X.0dAd
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                C1044210dAe c1044210dAeMl12;
                InterfaceC2377009Cz interfaceC2377009Cz;
                if (((C1043390d9K) obj).LIZ && (c1044210dAeMl12 = this.LIZ.ml1()) != null && (interfaceC2377009Cz = c1044210dAeMl12.d) != null) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    linkedHashSet.addAll(c1044210dAeMl12.c);
                    interfaceC2377009Cz.LIZ(linkedHashSet);
                }
            }
        });
    }

    public C1044170dAa(InterfaceC1041790d6k adapterContext) {
        Intrinsics.checkNotNullParameter(adapterContext, "adapterContext");
        this.g = adapterContext;
    }
}
