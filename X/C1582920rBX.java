package X;

import X.C05F3;
import X.C1581030r8U;
import X.C1581080r8Z;
import X.C1592980rRl;
import X.C1596560rXX;
import Y.AConsumerS119S0100000_32;
import Y.AFunctionS464S0100000_32;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.message.ITextPieceImage;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.interactivity.api.emoji.FusionEmoji;
import com.bytedance.android.livesdk.interactivity.comment.newinput.framework.InputSectionType;
import com.bytedance.android.livesdk.interactivity.service.model.ICommunityRoomAuthStatus;
import com.bytedance.android.livesdk.interactivity.service.textrender.data.RenderPiece;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiPredicate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.ALambdaS956S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import me.drakeet.multitype.Items;

/* renamed from: X.0rBX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1582920rBX implements InterfaceC1582650rB6<C1582970rBc, InterfaceC1582390rAg> {
    public static final C1582420rAj LIZLLL = new InterfaceC1582390rAg() { // from class: X.0rAj
        @Override // X.InterfaceC1582390rAg
        public final int LJII() {
            return 0;
        }

        @Override // X.InterfaceC1582390rAg
        public final long LJIJJLI() {
            return 0L;
        }
    };
    public C1582970rBc LIZIZ;
    public final InputSectionType LIZ = InputSectionType.WORD_ASSOCIATE;
    public final C1582930rBY LIZJ = new InterfaceC1582390rAg() { // from class: X.0rBY
        @Override // X.InterfaceC1582390rAg
        public final long LJIJJLI() {
            C1582970rBc c1582970rBc = this.LIZ.LIZIZ;
            if (c1582970rBc != null) {
                return c1582970rBc.q;
            }
            return 0L;
        }

        @Override // X.InterfaceC1582390rAg
        public final int LJII() {
            C1582970rBc c1582970rBc = this.LIZ.LIZIZ;
            if (c1582970rBc == null || c1582970rBc.g.getVisibility() != 0) {
                return 0;
            }
            return (int) c1582970rBc.d;
        }
    };

    @Override // X.InterfaceC1582650rB6
    public final void LIZ() {
    }

    @Override // X.InterfaceC1582650rB6
    public final void LJ() {
    }

    @Override // X.InterfaceC1582650rB6
    public final void LJFF() {
    }

    @Override // X.InterfaceC1582650rB6
    public final void LJI(boolean z) {
    }

    @Override // X.InterfaceC1582650rB6
    public final InputSectionType LIZIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1582650rB6
    public final AbstractC1581920r9v LIZJ() {
        return this.LIZIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1582650rB6
    public final void LIZLLL() {
        C1582970rBc c1582970rBc = this.LIZIZ;
        if (c1582970rBc != 0) {
            List<?> list = c1582970rBc.i.a;
            if ((list instanceof List) && list != null && !list.isEmpty() && ((C1581080r8Z) CollectionsKt___CollectionsKt.first((List) list)).LJIIIIZZ) {
                c1582970rBc.LJIIIZ(list);
            }
            Disposable disposable = c1582970rBc.k;
            if (disposable != null) {
                disposable.dispose();
            }
            c1582970rBc.k = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v24, types: [X.0rBb] */
    @Override // X.InterfaceC1582650rB6
    public final View LJII(AbstractC1582200rAN panelBridge) {
        View viewInflate;
        EditText editText;
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        IRoomAuthStatus roomAuthStatus;
        ICommunityRoomAuthStatus iCommunityRoomAuthStatus;
        Intrinsics.checkNotNullParameter(panelBridge, "panelBridge");
        FragmentActivity fragmentActivityLJJIJIIJIL = panelBridge.LJJIJIIJIL();
        if (fragmentActivityLJJIJIIJIL == null || (viewInflate = LayoutInflater.from(fragmentActivityLJJIJIIJIL).inflate(R.layout.__res_0x7f0d4268, (ViewGroup) null)) == null) {
            return null;
        }
        final C1582970rBc c1582970rBc = new C1582970rBc(viewInflate, panelBridge);
        Context contextLJJIJL = c1582970rBc.b.LJJIJL();
        if (contextLJJIJL != null && (editText = c1582970rBc.b.LJIIIZ) != null) {
            c1582970rBc.j = new C1583100rBp(editText);
            c1582970rBc.h.setLayoutManager(new LinearLayoutManager(contextLJJIJL, 0, false));
            c1582970rBc.h.setPadding(UtilityKotlinExtentionsKt.LJIIJ(5), 0, 0, 0);
            c1582970rBc.h.setClipToPadding(false);
            RecyclerView recyclerView = c1582970rBc.h;
            final Resources resources = contextLJJIJL.getResources();
            final int iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(7);
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration(resources, iLJIIJ) { // from class: X.05RO
                public final Drawable a;
                public final int b;
                public final int c = 0;

                {
                    this.a = new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.transparent));
                    this.b = iLJIIJ;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void onDraw(Canvas canvas, RecyclerView recyclerView2, RecyclerView.State state) {
                    int i = 0;
                    if (this.c == 0) {
                        int paddingTop = recyclerView2.getPaddingTop();
                        int height = recyclerView2.getHeight() - recyclerView2.getPaddingBottom();
                        int childCount = recyclerView2.getChildCount();
                        while (i < childCount) {
                            View childAt = recyclerView2.getChildAt(i);
                            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
                            int right = childAt.getRight() + marginLayoutParams.rightMargin;
                            this.a.setBounds(right, paddingTop, this.b + right, height);
                            this.a.draw(canvas);
                            if (i == 0) {
                                int left = childAt.getLeft() - marginLayoutParams.leftMargin;
                                this.a.setBounds(left - this.b, paddingTop, left, height);
                                this.a.draw(canvas);
                            }
                            i++;
                        }
                        return;
                    }
                    int paddingLeft = recyclerView2.getPaddingLeft();
                    int width = recyclerView2.getWidth() - recyclerView2.getPaddingRight();
                    int childCount2 = recyclerView2.getChildCount();
                    while (i < childCount2) {
                        View childAt2 = recyclerView2.getChildAt(i);
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) childAt2.getLayoutParams();
                        int bottom = childAt2.getBottom() + marginLayoutParams2.bottomMargin;
                        this.a.setBounds(paddingLeft, bottom, width, this.b + bottom);
                        this.a.draw(canvas);
                        if (i == 0) {
                            int top = childAt2.getTop() - marginLayoutParams2.topMargin;
                            this.a.setBounds(paddingLeft, top - this.b, width, top);
                            this.a.draw(canvas);
                        }
                        i++;
                    }
                }

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView2, RecyclerView.State state) {
                    if (this.c == 0) {
                        if (recyclerView2.getChildAdapterPosition(view) == 0) {
                            rect.left = this.b;
                        }
                        rect.right = this.b;
                    } else {
                        if (recyclerView2.getChildAdapterPosition(view) == 0) {
                            rect.top = this.b;
                        }
                        rect.bottom = this.b;
                    }
                }
            });
            C849740XEz c849740XEz = c1582970rBc.i;
            final AbstractC1582200rAN abstractC1582200rAN = c1582970rBc.b;
            final long j = abstractC1582200rAN.LJIIJ;
            c849740XEz.LLLLJI(C1581080r8Z.class, new C0XF0<C1581080r8Z, C1581030r8U>(abstractC1582200rAN, j) { // from class: X.0r8b
                public final AbstractC1582200rAN b;
                public final long c;

                {
                    this.b = abstractC1582200rAN;
                    this.c = j;
                }

                @Override // X.C0XF0
                public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                    Intrinsics.checkNotNullParameter(inflater, "inflater");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3ee9, parent, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    return new C1581030r8U(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.b, this.c);
                }

                @Override // X.C0XF0
                public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C1581080r8Z c1581080r8Z) {
                    Map<String, String> map;
                    String str;
                    RenderPiece renderPiece;
                    final C1581030r8U holder = (C1581030r8U) viewHolder;
                    final C1581080r8Z item = c1581080r8Z;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    Intrinsics.checkNotNullParameter(item, "item");
                    holder.getClass();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, null);
                    holder.c.setText("");
                    UtilityKotlinExtentionsKt.LJIJI(holder.e);
                    IText iText = item.LIZIZ;
                    if (iText != null) {
                        float textSize = holder.c.getTextSize();
                        AnonymousClass0671.LIZ.getClass();
                        C1596210rWy c1596210rWy = C1596210rWy.LIZIZ;
                        C1586890rHw c1586890rHwLIZIZ = C1596210rWy.LIZIZ(iText, null);
                        if (c1586890rHwLIZIZ.LIZ.size() == 1 && (renderPiece = (RenderPiece) CollectionsKt___CollectionsKt.firstOrNull((List) c1586890rHwLIZIZ.LIZ)) != null && renderPiece.getImageValue() != null) {
                            Iterator<RenderPiece> it = c1586890rHwLIZIZ.LIZ.iterator();
                            while (it.hasNext()) {
                                ITextPieceImage imageValue = it.next().getImageValue();
                                if (imageValue != null) {
                                    int scalingRate = (int) (imageValue.getScalingRate() * textSize);
                                    if (imageValue.getScalingRate() > 0.0f) {
                                        imageValue.setScaleType(ITextPieceImage.ScaleType.FIT_Y);
                                        imageValue.setHeight(scalingRate);
                                    }
                                }
                            }
                        }
                        C1589500rM9.LIZJ(c1586890rHwLIZIZ, new InterfaceC1589520rMB() { // from class: com.bytedance.android.livesdk.interactivity.comment.input.wordassociation.ui.WordAssociationResultViewHolder$bind$2
                            @Override // X.InterfaceC1589520rMB
                            public final void LIZ(IImageModel model) {
                                Intrinsics.checkNotNullParameter(model, "model");
                            }

                            @Override // X.InterfaceC1589520rMB
                            public final void LIZIZ(C1592980rRl rendResult) {
                                Intrinsics.checkNotNullParameter(rendResult, "rendResult");
                            }

                            @Override // X.InterfaceC1589520rMB
                            public final void LIZLLL(final C1592980rRl rendResult) {
                                Intrinsics.checkNotNullParameter(rendResult, "rendResult");
                                holder.c.setText(rendResult.LIZ);
                                final C1581030r8U c1581030r8U = holder;
                                View view = c1581030r8U.itemView;
                                final C1581080r8Z c1581080r8Z2 = item;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, C05F3.LIZ(500L, new Function1<View, Unit>() { // from class: com.bytedance.android.livesdk.interactivity.comment.input.wordassociation.ui.WordAssociationResultViewHolder$bind$2$onSpanRendFinish$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(View view2) {
                                        View it2 = view2;
                                        Intrinsics.checkNotNullParameter(it2, "it");
                                        C1581030r8U c1581030r8U2 = c1581030r8U;
                                        Context context = it2.getContext();
                                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                        C1581080r8Z c1581080r8Z3 = c1581080r8Z2;
                                        String string = rendResult.LIZ.toString();
                                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                        c1581030r8U2.h2(context, c1581080r8Z3, StringsKt__StringsKt.trim((CharSequence) string).toString(), c1581030r8U.a);
                                        return Unit.INSTANCE;
                                    }
                                }));
                            }

                            @Override // X.InterfaceC1589520rMB
                            public final void LIZJ(final SpannableString spannable, C1596560rXX info) {
                                Intrinsics.checkNotNullParameter(spannable, "spannable");
                                Intrinsics.checkNotNullParameter(info, "info");
                                holder.c.setText(spannable);
                                final C1581030r8U c1581030r8U = holder;
                                View view = c1581030r8U.itemView;
                                final C1581080r8Z c1581080r8Z2 = item;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, C05F3.LIZ(500L, new Function1<View, Unit>() { // from class: com.bytedance.android.livesdk.interactivity.comment.input.wordassociation.ui.WordAssociationResultViewHolder$bind$2$onDone$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(View view2) {
                                        View it2 = view2;
                                        Intrinsics.checkNotNullParameter(it2, "it");
                                        C1581030r8U c1581030r8U2 = c1581030r8U;
                                        Context context = it2.getContext();
                                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                        C1581080r8Z c1581080r8Z3 = c1581080r8Z2;
                                        String string = spannable.toString();
                                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                        c1581030r8U2.h2(context, c1581080r8Z3, StringsKt__StringsKt.trim((CharSequence) string).toString(), c1581030r8U.a);
                                        return Unit.INSTANCE;
                                    }
                                }));
                            }
                        }, null, false, 28);
                        if (item.LIZ == 3 && (map = item.LIZLLL) != null && (str = map.get("fusion_emoji_list")) != null) {
                            RecyclerView recyclerView2 = holder.e;
                            if (recyclerView2 != null) {
                                recyclerView2.setLayoutManager(holder.g);
                            }
                            RecyclerView recyclerView3 = holder.e;
                            if (recyclerView3 != null) {
                                C849740XEz c849740XEz2 = holder.f;
                                c849740XEz2.LLLLJI(FusionEmoji.class, new C1581010r8S(holder.a, item, holder.b));
                                recyclerView3.setAdapter(c849740XEz2);
                            }
                            List listLIZ = GsonHelper.LIZ(FusionEmoji.class, str);
                            Intrinsics.checkNotNullExpressionValue(listLIZ, "fromJsonArray(...)");
                            if (((ArrayList) listLIZ).size() > 0) {
                                UtilityKotlinExtentionsKt.LJIL(holder.e);
                                LinearLayout linearLayout = holder.d;
                                if (linearLayout != null) {
                                    UtilityKotlinExtentionsKt.LJIL(linearLayout);
                                }
                                Items items = new Items();
                                items.addAll(listLIZ);
                                C849740XEz c849740XEz3 = holder.f;
                                c849740XEz3.a = items;
                                c849740XEz3.notifyDataSetChanged();
                            }
                        }
                    }
                }
            });
            c1582970rBc.h.setAdapter(c1582970rBc.i);
            IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
            if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(c1582970rBc.b.LJJIJLIJ(), 0L)) != null && (room = roomDataContext.getRoom()) != null && (value = room.getValue()) != null && (roomAuthStatus = value.getRoomAuthStatus()) != null && (iCommunityRoomAuthStatus = (ICommunityRoomAuthStatus) roomAuthStatus.castToOrNull(ICommunityRoomAuthStatus.class)) != null && (iCommunityRoomAuthStatus.getWordAssociation() == 0 || iCommunityRoomAuthStatus.getWordAssociation() == 1)) {
                c1582970rBc.b.LJIILL(new InterfaceC1582060rA9() { // from class: X.0rBa
                    @Override // X.InterfaceC1582060rA9
                    public final void onUpdate() {
                        C1582970rBc c1582970rBc2 = c1582970rBc;
                        boolean zLJJL = c1582970rBc2.b.LJJL();
                        boolean zLJJIFFI = c1582970rBc.b.LJJIFFI();
                        if (zLJJL || zLJJIFFI) {
                            c1582970rBc2.LJII();
                        }
                        c1582970rBc2.l = true;
                        C1583100rBp c1583100rBp = c1582970rBc2.j;
                        if (c1583100rBp != null) {
                            MainThreadPostUtils.LJ(new RunnableC1583090rBo(c1583100rBp));
                        }
                    }
                });
                c1582970rBc.b.LJIIIIZZ(new InterfaceC1583060rBl() { // from class: X.0rBb
                    @Override // X.InterfaceC1583060rBl
                    public final void onUpdate(boolean z) {
                        C1582970rBc c1582970rBc2 = c1582970rBc;
                        if (c1582970rBc2.b.LJJL() || z) {
                            c1582970rBc2.LJII();
                        }
                        c1582970rBc2.l = true;
                        C1583100rBp c1583100rBp = c1582970rBc2.j;
                        if (c1583100rBp != null) {
                            MainThreadPostUtils.LJ(new RunnableC1583090rBo(c1583100rBp));
                        }
                    }
                });
                Disposable disposable = c1582970rBc.k;
                if (disposable != null) {
                    disposable.dispose();
                }
                C1583100rBp c1583100rBp = c1582970rBc.j;
                if (c1583100rBp != null) {
                    Observable<R> map = c1583100rBp.map(new AFunctionS464S0100000_32((Function1) new ALambdaS916S0100000_32(c1582970rBc, 705), 26));
                    final ALambdaS956S0100000_19 aLambdaS956S0100000_19 = new ALambdaS956S0100000_19(c1582970rBc, 1);
                    Observable observableDistinctUntilChanged = map.distinctUntilChanged((BiPredicate<? super R, ? super R>) new BiPredicate(aLambdaS956S0100000_19) { // from class: X.0rBZ
                        public final /* synthetic */ Function2 LIZ;

                        {
                            Intrinsics.checkNotNullParameter(aLambdaS956S0100000_19, "function");
                            this.LIZ = aLambdaS956S0100000_19;
                        }

                        @Override // io.reactivex.functions.BiPredicate
                        public final /* synthetic */ boolean test(Object obj, Object obj2) {
                            return ((Boolean) this.LIZ.invoke(obj, obj2)).booleanValue();
                        }
                    });
                    Long inputWordAssociationInterval = c1582970rBc.e;
                    Intrinsics.checkNotNullExpressionValue(inputWordAssociationInterval, "inputWordAssociationInterval");
                    Observable map2 = observableDistinctUntilChanged.debounce(inputWordAssociationInterval.longValue(), TimeUnit.MILLISECONDS).switchMap(new AFunctionS464S0100000_32((Function1) new ALambdaS916S0100000_32(c1582970rBc, 706), 26)).map(new AFunctionS464S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(263), 26));
                    C1637570sbg c1637570sbg = RxUtil.LIZ;
                    c1582970rBc.k = map2.compose(new C945080aal()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(c1582970rBc, 707), 311), new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(c1582970rBc, 708), 311));
                }
            }
        }
        this.LIZIZ = c1582970rBc;
        return viewInflate;
    }
}
