package X;

import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.als.search.authority.AlbumAuthorityFragment;
import com.ss.android.ugc.aweme.album.als.search.holder.AlbumAuthorityViewHolder;
import com.ss.android.ugc.aweme.album.als.search.holder.AlbumSearchPageViewHolder;
import com.ss.android.ugc.aweme.album.als.search.holder.AlbumSearchRecDataAdapter;
import com.ss.android.ugc.aweme.album.als.search.holder.AlbumSearchRecItemViewHolder;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.album.performance.AlbumExecutors;
import com.ss.android.ugc.aweme.album.utils.AvAlbumMobUtilsKt$mobAlbumSearchMidPageFirstFrameDuration$$inlined$runOnIOThread$1;
import com.ss.android.ugc.aweme.album.utils.AvAlbumMobUtilsKt$mobAlbumSearchPrimaryCategoryShow$$inlined$runOnIOThread$1;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* renamed from: X.0QUk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C675390QUk extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final C0QRW a;
    public final Function0<C0QU6> b;
    public final ArrayList<C0QUG> c;
    public long d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.c.size() + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (i == getItemCount() - 1) {
            return -1;
        }
        C0QUG c0qug = (C0QUG) CollectionsKt___CollectionsKt.getOrNull(this.c, i);
        if (c0qug != null) {
            return c0qug.LIZJ;
        }
        return super.getItemViewType(i);
    }

    public C675390QUk(C0QRW albumSearchDependency, Function0<C0QU6> albumSearchAction) {
        Intrinsics.checkNotNullParameter(albumSearchDependency, "albumSearchDependency");
        Intrinsics.checkNotNullParameter(albumSearchAction, "albumSearchAction");
        this.a = albumSearchDependency;
        this.b = albumSearchAction;
        this.c = new ArrayList<>();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        AlbumSearchRecDataAdapter albumSearchRecDataAdapter;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof AlbumSearchPageViewHolder) {
            C0QUG c0qug = (C0QUG) CollectionsKt___CollectionsKt.getOrNull(this.c, i);
            AlbumSearchPageViewHolder albumSearchPageViewHolder = (AlbumSearchPageViewHolder) holder;
            if (c0qug == null) {
                albumSearchPageViewHolder.getClass();
            } else {
                Object value = albumSearchPageViewHolder.c.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                ((TextView) value).setText(c0qug.LIZ);
                albumSearchPageViewHolder.h2().setLayoutManager(albumSearchPageViewHolder.e);
                RecyclerView.Adapter adapter = albumSearchPageViewHolder.h2().getAdapter();
                if (!(adapter instanceof AlbumSearchRecDataAdapter) || (albumSearchRecDataAdapter = (AlbumSearchRecDataAdapter) adapter) == null) {
                    albumSearchRecDataAdapter = new AlbumSearchRecDataAdapter(c0qug.LIZJ, albumSearchPageViewHolder.a, albumSearchPageViewHolder.b);
                }
                albumSearchPageViewHolder.h2().setAdapter(albumSearchRecDataAdapter);
                albumSearchPageViewHolder.h2().setOverScrollMode(2);
                albumSearchRecDataAdapter.d = c0qug;
                albumSearchRecDataAdapter.notifyDataSetChanged();
                if (albumSearchPageViewHolder.f) {
                    C0RSX c0rsxLJJLIIIJLJLI = C2268221DjV.LIZ().LJJLIIIJLJLI();
                    Object value2 = albumSearchPageViewHolder.c.getValue();
                    Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                    c0rsxLJJLIIIJLJLI.zoomView((View) value2, true);
                }
            }
            AvAlbumModel avAlbumModelInvoke = this.a.LIZ.invoke();
            if (c0qug != null) {
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, AlbumExecutors.LIZIZ(), null, new AvAlbumMobUtilsKt$mobAlbumSearchPrimaryCategoryShow$$inlined$runOnIOThread$1(null, avAlbumModelInvoke, c0qug), 2, null);
            }
            if (i != 0 || this.d == 0) {
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, AlbumExecutors.LIZIZ(), null, new AvAlbumMobUtilsKt$mobAlbumSearchMidPageFirstFrameDuration$$inlined$runOnIOThread$1(null, this.a.LIZ.invoke(), System.currentTimeMillis() - this.d), 2, null);
            return;
        }
        if (!(holder instanceof AlbumAuthorityViewHolder)) {
            return;
        }
        final AlbumAuthorityViewHolder albumAuthorityViewHolder = (AlbumAuthorityViewHolder) holder;
        FrameLayout frameLayout = albumAuthorityViewHolder.a;
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        if (layoutParams != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (i == 0) {
                marginLayoutParams.topMargin = (int) C736230Sna.LIZ(33.0f);
            } else {
                marginLayoutParams.topMargin = (int) C736230Sna.LIZ(72.0f);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, marginLayoutParams);
            SpannableString spannableString = new SpannableString(albumAuthorityViewHolder.h2().getResources().getString(R.string.__res_0x7f110776));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ClickableSpan() { // from class: X.09Gt
                public long a;
                public final long b = 500;

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public final void updateDrawState(TextPaint ds) {
                    Intrinsics.checkNotNullParameter(ds, "ds");
                    ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#04498D"));
                }

                @Override // android.text.style.ClickableSpan
                public final void onClick(View widget) {
                    Intrinsics.checkNotNullParameter(widget, "widget");
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (Math.abs(jCurrentTimeMillis - this.a) > this.b) {
                        this.a = jCurrentTimeMillis;
                        KeyboardUtils.dismissKeyboard(widget);
                        FragmentActivity fragmentActivityTryAsFragmentActivity = ObjectExtKt.tryAsFragmentActivity(widget.getContext());
                        if (fragmentActivityTryAsFragmentActivity == null) {
                            return;
                        }
                        C2386709Gs c2386709Gs = AlbumAuthorityFragment.Companion;
                        AvAlbumModel avAlbumModelInvoke2 = albumAuthorityViewHolder.b.LIZ.invoke();
                        c2386709Gs.getClass();
                        C2386709Gs.LIZ(fragmentActivityTryAsFragmentActivity, avAlbumModelInvoke2);
                    }
                }
            }, spannableString.length() - 3, spannableString.length(), 33);
            albumAuthorityViewHolder.h2().setMovementMethod(LinkMovementMethod.getInstance());
            albumAuthorityViewHolder.h2().setText(spannableString, TextView.BufferType.SPANNABLE);
            if (!C2268221DjV.LIZ().LJJLIIIJLJLI().isFontScaleMode()) {
                return;
            }
            C2268221DjV.LIZ().LJJLIIIJLJLI().zoomView(albumAuthorityViewHolder.h2(), true);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == -1) {
            int i2 = AlbumAuthorityViewHolder.d;
            C0QRW albumSearchDependency = this.a;
            Intrinsics.checkNotNullParameter(albumSearchDependency, "albumSearchDependency");
            FrameLayout frameLayout = new FrameLayout(parent.getContext());
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
            marginLayoutParams.bottomMargin = (int) C736230Sna.LIZ(33.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, marginLayoutParams);
            frameLayout.setImportantForAccessibility(2);
            DmtTextView dmtTextView = new DmtTextView(parent.getContext());
            dmtTextView.setId(R.id.af__res_0x7f0a0790);
            SceneContextHookUtil.setViewInvokePoint(dmtTextView, "com.ss.android.ugc.aweme.album.als.search.holder.AlbumAuthorityViewHolder$Companion.create()");
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 17;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView, layoutParams);
            dmtTextView.setText(parent.getContext().getResources().getString(R.string.__res_0x7f110776));
            dmtTextView.setTextSize(1, AlbumSearchRecItemViewHolder.e);
            dmtTextView.setLineSpacing(C736230Sna.LIZ(2.0f), 1.0f);
            dmtTextView.setGravity(17);
            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99161823"));
            dmtTextView.setImportantForAccessibility(1);
            frameLayout.addView(dmtTextView);
            return new AlbumAuthorityViewHolder(frameLayout, albumSearchDependency);
        }
        int i3 = AlbumSearchPageViewHolder.g;
        C0QRW albumSearchDependency2 = this.a;
        Function0<C0QU6> albumSearchAction = this.b;
        Intrinsics.checkNotNullParameter(albumSearchDependency2, "albumSearchDependency");
        Intrinsics.checkNotNullParameter(albumSearchAction, "albumSearchAction");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d20db, parent, false);
        if (i == 1) {
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ((ViewGroup.MarginLayoutParams) layoutParams2).height = AlbumSearchPageViewHolder.g;
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.requestLayout();
            }
        }
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.vh2);
        if (recyclerView != null) {
            if (i == 1 && (recyclerView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
                ViewGroup.LayoutParams layoutParams3 = recyclerView.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ((ViewGroup.MarginLayoutParams) layoutParams3).height = AlbumSearchPageViewHolder.h;
                recyclerView.requestLayout();
            }
            recyclerView.setHasFixedSize(true);
            recyclerView.setNestedScrollingEnabled(false);
            recyclerView.addItemDecoration(new C2250008kx(AlbumSearchPageViewHolder.i, AlbumSearchPageViewHolder.j));
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new AlbumSearchPageViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, albumSearchDependency2, albumSearchAction);
    }
}
