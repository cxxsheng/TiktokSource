package X;

import android.content.Intent;
import android.database.Cursor;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResultLauncher;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.im.abtest.ImAlbumRefactorExp;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewholder.MediaChooseViewHolder2;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewmodel.MediaChooseViewModel2;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LsG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C560770LsG {
    public final InterfaceC560780LsH LIZ;

    public C560770LsG(MediaChooseViewModel2 viewModel, ActivityResultLauncher<Intent> launcher, String conversationId) {
        InterfaceC560780LsH interfaceC560780LsH;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        if (ImAlbumRefactorExp.LIZ()) {
            interfaceC560780LsH = new InterfaceC560780LsH() { // from class: X.0Ls7
                public C560670Ls6 LIZ;

                @Override // X.InterfaceC560780LsH
                public final void LIZJ(Cursor cursor) {
                }

                @Override // X.InterfaceC560780LsH
                public final RecyclerView.Adapter<MediaChooseViewHolder2> LIZ() {
                    return this.LIZ;
                }

                @Override // X.InterfaceC560780LsH
                public final void notifyDataSetChanged() {
                    C560670Ls6 c560670Ls6 = this.LIZ;
                    if (c560670Ls6 != null) {
                        c560670Ls6.notifyDataSetChanged();
                    }
                }

                @Override // X.InterfaceC560780LsH
                public final int getItemCount() {
                    C560670Ls6 c560670Ls6 = this.LIZ;
                    if (c560670Ls6 != null) {
                        return c560670Ls6.getItemCount();
                    }
                    return 0;
                }

                @Override // X.InterfaceC560780LsH
                public final void LIZIZ(List<MediaModel> list) {
                    C560670Ls6 c560670Ls6 = this.LIZ;
                    if (c560670Ls6 != null) {
                        if (list == null) {
                            list = new ArrayList<>();
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("refreshdata size ");
                        sb.append(Integer.valueOf(list.size()));
                        sb.append(' ');
                        C566920M5f.LIZ(StringBuilderCache.release(sb));
                        ((ArrayList) c560670Ls6.e).clear();
                        ((ArrayList) c560670Ls6.e).addAll(list);
                        c560670Ls6.notifyDataSetChanged();
                    }
                }

                @Override // X.InterfaceC560780LsH
                public final void LIZLLL(MediaChooseViewModel2 viewModel2, ActivityResultLauncher<Intent> launcher2, String conversationId2) {
                    Intrinsics.checkNotNullParameter(viewModel2, "viewModel");
                    Intrinsics.checkNotNullParameter(launcher2, "launcher");
                    Intrinsics.checkNotNullParameter(conversationId2, "conversationId");
                    this.LIZ = new C560670Ls6(viewModel2, launcher2, conversationId2);
                }
            };
        } else {
            interfaceC560780LsH = new InterfaceC560780LsH() { // from class: X.0LsF
                public C0M6V LIZ;

                @Override // X.InterfaceC560780LsH
                public final void LIZIZ(List<MediaModel> list) {
                }

                @Override // X.InterfaceC560780LsH
                public final RecyclerView.Adapter<MediaChooseViewHolder2> LIZ() {
                    return this.LIZ;
                }

                @Override // X.InterfaceC560780LsH
                public final void notifyDataSetChanged() {
                    C0M6V c0m6v = this.LIZ;
                    if (c0m6v != null) {
                        c0m6v.notifyDataSetChanged();
                    }
                }

                @Override // X.InterfaceC560780LsH
                public final int getItemCount() {
                    C0M6V c0m6v = this.LIZ;
                    if (c0m6v != null) {
                        return c0m6v.getItemCount();
                    }
                    return 0;
                }

                @Override // X.InterfaceC560780LsH
                public final void LIZJ(Cursor cursor) {
                    C0M6V c0m6v = this.LIZ;
                    if (c0m6v != null) {
                        c0m6v.LLLLLJIL(cursor);
                    }
                }

                /* JADX WARN: Type inference failed for: r0v3, types: [X.0M6V] */
                @Override // X.InterfaceC560780LsH
                public final void LIZLLL(final MediaChooseViewModel2 viewModel2, final ActivityResultLauncher<Intent> launcher2, final String conversationId2) {
                    Intrinsics.checkNotNullParameter(viewModel2, "viewModel");
                    Intrinsics.checkNotNullParameter(launcher2, "launcher");
                    Intrinsics.checkNotNullParameter(conversationId2, "conversationId");
                    this.LIZ = new C0M6T<MediaChooseViewHolder2>(viewModel2, launcher2, conversationId2) { // from class: X.0M6V
                        public static final int i = UExKt.LIZIZ(72);
                        public final MediaChooseViewModel2 d;
                        public final ActivityResultLauncher<Intent> e;
                        public final String f;
                        public final int g;
                        public int h;

                        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                        public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
                            MediaChooseViewHolder2 holder = (MediaChooseViewHolder2) viewHolder;
                            Intrinsics.checkNotNullParameter(holder, "holder");
                            super.onViewAttachedToWindow(holder);
                            holder.onAttachedToWindow();
                        }

                        @Override // X.C0M6T
                        public final int LLLLJI(Cursor cursor) {
                            if (cursor == null || !C0M6X.LIZ(cursor.getString(this.h))) {
                                return 0;
                            }
                            return this.g;
                        }

                        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                        public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
                            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0Lmq
                                public static final int a = UExKt.LIZIZ(4);
                                public static final int b = UExKt.LIZIZ(8);

                                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                                public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                                    Intrinsics.checkNotNullParameter(view, "view");
                                    Intrinsics.checkNotNullParameter(parent, "parent");
                                    Intrinsics.checkNotNullParameter(state, "state");
                                    RecyclerView.LayoutManager layoutManager = parent.getLayoutManager();
                                    if (layoutManager != null) {
                                        int itemCount = layoutManager.getItemCount();
                                        int childAdapterPosition = parent.getChildAdapterPosition(view);
                                        if (childAdapterPosition == 0) {
                                            outRect.left = b;
                                            outRect.right = a;
                                        } else if (childAdapterPosition == itemCount - 1) {
                                            outRect.right = b;
                                        } else {
                                            outRect.right = a;
                                        }
                                    }
                                }
                            });
                            super.onAttachedToRecyclerView(recyclerView);
                        }

                        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                        public final void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
                            MediaChooseViewHolder2 holder = (MediaChooseViewHolder2) viewHolder;
                            Intrinsics.checkNotNullParameter(holder, "holder");
                            super.onViewDetachedFromWindow(holder);
                            holder.a.ul1().removeObserver(holder.o);
                        }

                        /* JADX WARN: Removed duplicated region for block: B:12:0x0076  */
                        @Override // X.C0M6T
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void LLLLL(android.database.Cursor r13) {
                            /*
                                r12 = this;
                                java.lang.String r0 = "cursor"
                                r7 = r13
                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                                java.lang.String r0 = "_id"
                                int r0 = r7.getColumnIndexOrThrow(r0)
                                r12.b = r0
                                r3 = 104503(0x19837, float:1.4644E-40)
                                boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7)
                                java.lang.String r2 = "mime_type"
                                if (r0 != 0) goto L76
                                r0 = 1
                                java.lang.Object[] r8 = new java.lang.Object[r0]
                                r1 = 0
                                r8[r1] = r2
                                boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7, r8)
                                if (r0 != 0) goto L76
                                com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
                                r3.<init>()
                                com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
                                java.lang.String r0 = "(Ljava/lang/String;)I"
                                r10.<init>(r1, r0)
                                r0 = -1502247782(0xffffffffa675849a, float:-8.518116E-16)
                                r10.setHashTokenValue(r0)
                                r10.psm = r1
                                r4 = 104503(0x19837, float:1.4644E-40)
                                java.lang.String r5 = "android/database/Cursor"
                                java.lang.String r6 = "getColumnIndex"
                                java.lang.String r9 = "int"
                                com.bytedance.helios.statichook.api.Result r1 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
                                boolean r0 = r1.isIntercept()
                                if (r0 == 0) goto L65
                                java.lang.String r5 = "android/database/Cursor"
                                java.lang.String r6 = "getColumnIndex"
                                java.lang.Object r9 = r1.getReturnValue()
                                r11 = 0
                                r3.postInvoke(r4, r5, r6, r7, r8, r9, r10, r11)
                                java.lang.Object r0 = r1.getReturnValue()
                                java.lang.Integer r0 = (java.lang.Integer) r0
                                int r0 = r0.intValue()
                            L62:
                                r12.h = r0
                                return
                            L65:
                                int r0 = r7.getColumnIndex(r2)
                                java.lang.String r5 = "android/database/Cursor"
                                java.lang.String r6 = "getColumnIndex"
                                java.lang.Integer r9 = java.lang.Integer.valueOf(r0)
                                r11 = 1
                                r3.postInvoke(r4, r5, r6, r7, r8, r9, r10, r11)
                                goto L62
                            L76:
                                int r0 = r7.getColumnIndex(r2)
                                goto L62
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C0M6V.LLLLL(android.database.Cursor):void");
                        }

                        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                        public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i2) {
                            Intrinsics.checkNotNullParameter(parent, "parent");
                            int i3 = C560700Ls9.v;
                            return C560690Ls8.LIZ(parent, this.d, this.f, this.e);
                        }

                        {
                            Intrinsics.checkNotNullParameter(viewModel2, "viewModel");
                            Intrinsics.checkNotNullParameter(launcher2, "launcher");
                            Intrinsics.checkNotNullParameter(conversationId2, "conversationId");
                            this.d = viewModel2;
                            this.e = launcher2;
                            this.f = conversationId2;
                            this.g = 1;
                        }

                        @Override // X.C0M6T
                        public final void LLLLLILLIL(RecyclerView.ViewHolder viewHolder, Cursor cursor, int i2) {
                            MediaChooseViewHolder2 holder = (MediaChooseViewHolder2) viewHolder;
                            Intrinsics.checkNotNullParameter(holder, "holder");
                            if (cursor != null) {
                                MediaModel mediaModelPl1 = this.d.pl1(cursor);
                                int i3 = i;
                                holder.l2(mediaModelPl1, i3, i3, cursor, i2);
                            }
                        }
                    };
                }
            };
        }
        this.LIZ = interfaceC560780LsH;
        interfaceC560780LsH.LIZLLL(viewModel, launcher, conversationId);
    }
}
