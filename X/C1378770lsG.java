package X;

import android.text.Editable;
import android.widget.EditText;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.InfiniStickerPanelMobHelper;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.InfiniStickerPanelScene;
import com.ss.android.ugc.gamora.editor.sticker.panel.ui.SearchStickerRecyclerViewAdapter;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import com.ss.ugc.effectplatform.model.net.InfoStickerListModel;
import com.ss.ugc.effectplatform.model.net.InfoStickerListResponse;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lsG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1378770lsG implements Function0<Unit>, InterfaceC1380260luf {
    public boolean a;
    public final /* synthetic */ InfiniStickerPanelScene b;

    @Override // kotlin.jvm.functions.Function0
    public final /* bridge */ /* synthetic */ Unit invoke() {
        LIZJ();
        return Unit.INSTANCE;
    }

    public final void LIZJ() {
        Editable text;
        Editable text2;
        InfiniStickerPanelScene infiniStickerPanelScene = this.b;
        if (!infiniStickerPanelScene.K || this.a) {
            return;
        }
        this.a = true;
        Editable text3 = null;
        int itemCount = 0;
        if (infiniStickerPanelScene.L) {
            final String strLIZ = InfiniStickerPanelMobHelper.LIZ(infiniStickerPanelScene.LLJJJIL(), "search", "recommend_load_more", null, 4);
            InterfaceC1379250lt2 interfaceC1379250lt2Invoke = this.b.getUiActions().LJ.invoke();
            SearchStickerRecyclerViewAdapter searchStickerRecyclerViewAdapter = this.b.z;
            if (searchStickerRecyclerViewAdapter != null) {
                itemCount = searchStickerRecyclerViewAdapter.getItemCount();
            }
            final InfiniStickerPanelScene infiniStickerPanelScene2 = this.b;
            interfaceC1379250lt2Invoke.LJIILJJIL(itemCount, new IEffectPlatformBaseListener<InfoStickerListResponse>() { // from class: X.0lsU
                @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                public final void onSuccess(InfoStickerListResponse infoStickerListResponse) {
                    boolean zBooleanValue;
                    List<InfoStickerEffect> sticker_list;
                    SearchStickerRecyclerViewAdapter searchStickerRecyclerViewAdapter2;
                    SearchStickerRecyclerViewAdapter searchStickerRecyclerViewAdapter3;
                    Boolean has_more;
                    InfoStickerListResponse response = infoStickerListResponse;
                    Intrinsics.checkNotNullParameter(response, "response");
                    InfiniStickerPanelScene infiniStickerPanelScene3 = infiniStickerPanelScene2;
                    InfoStickerListModel data = response.getData();
                    if (data != null && (has_more = data.getHas_more()) != null) {
                        zBooleanValue = has_more.booleanValue();
                    } else {
                        zBooleanValue = true;
                    }
                    infiniStickerPanelScene3.K = zBooleanValue;
                    InfiniStickerPanelScene infiniStickerPanelScene4 = infiniStickerPanelScene2;
                    if (!infiniStickerPanelScene4.K && (searchStickerRecyclerViewAdapter3 = infiniStickerPanelScene4.z) != null) {
                        searchStickerRecyclerViewAdapter3.LLLLJI(true);
                    }
                    InfoStickerListModel data2 = response.getData();
                    if (data2 != null && (sticker_list = data2.getSticker_list()) != null && (searchStickerRecyclerViewAdapter2 = infiniStickerPanelScene2.z) != null) {
                        searchStickerRecyclerViewAdapter2.LLLLIL(sticker_list);
                    }
                    infiniStickerPanelScene2.LLJJJIL().LIZJ(strLIZ);
                }

                @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                public final void onFail(InfoStickerListResponse infoStickerListResponse, ExceptionResult exception) {
                    Intrinsics.checkNotNullParameter(exception, "exception");
                    infiniStickerPanelScene2.LLJJJIL().LIZIZ(strLIZ, infoStickerListResponse, exception);
                }
            });
            return;
        }
        EditText editTextLLJLIL = infiniStickerPanelScene.LLJLIL();
        if (editTextLLJLIL != null) {
            text = editTextLLJLIL.getText();
        } else {
            text = null;
        }
        if (String.valueOf(text).length() == 0) {
            return;
        }
        InfiniStickerPanelMobHelper infiniStickerPanelMobHelperLLJJJIL = this.b.LLJJJIL();
        EditText editTextLLJLIL2 = this.b.LLJLIL();
        if (editTextLLJLIL2 != null) {
            text2 = editTextLLJLIL2.getText();
        } else {
            text2 = null;
        }
        final String strLIZ2 = InfiniStickerPanelMobHelper.LIZ(infiniStickerPanelMobHelperLLJJJIL, null, "search_load_more", String.valueOf(text2), 1);
        InterfaceC1379250lt2 interfaceC1379250lt2Invoke2 = this.b.getUiActions().LJ.invoke();
        EditText editTextLLJLIL3 = this.b.LLJLIL();
        if (editTextLLJLIL3 != null) {
            text3 = editTextLLJLIL3.getText();
        }
        String strValueOf = String.valueOf(text3);
        SearchStickerRecyclerViewAdapter searchStickerRecyclerViewAdapter2 = this.b.z;
        if (searchStickerRecyclerViewAdapter2 != null) {
            itemCount = searchStickerRecyclerViewAdapter2.getItemCount();
        }
        final InfiniStickerPanelScene infiniStickerPanelScene3 = this.b;
        interfaceC1379250lt2Invoke2.LJIJ(strValueOf, itemCount, new IEffectPlatformBaseListener<InfoStickerListResponse>() { // from class: X.0lsT
            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public final void onSuccess(InfoStickerListResponse infoStickerListResponse) {
                List<InfoStickerEffect> sticker_list;
                InfoStickerListModel data;
                boolean zBooleanValue;
                List<InfoStickerEffect> sticker_list2;
                SearchStickerRecyclerViewAdapter searchStickerRecyclerViewAdapter3;
                SearchStickerRecyclerViewAdapter searchStickerRecyclerViewAdapter4;
                Boolean has_more;
                List<InfoStickerEffect> sticker_list3;
                InfoStickerListResponse response = infoStickerListResponse;
                Intrinsics.checkNotNullParameter(response, "response");
                InfoStickerListModel data2 = response.getData();
                if (data2 != null) {
                    sticker_list = data2.getSticker_list();
                } else {
                    sticker_list = null;
                }
                if (sticker_list == null || ((data = response.getData()) != null && (sticker_list3 = data.getSticker_list()) != null && sticker_list3.isEmpty())) {
                    SearchStickerRecyclerViewAdapter searchStickerRecyclerViewAdapter5 = infiniStickerPanelScene3.z;
                    if (searchStickerRecyclerViewAdapter5 != null) {
                        searchStickerRecyclerViewAdapter5.LLLLL(true);
                    }
                    infiniStickerPanelScene3.LLLII();
                    return;
                }
                InfiniStickerPanelScene infiniStickerPanelScene4 = infiniStickerPanelScene3;
                InfoStickerListModel data3 = response.getData();
                if (data3 != null && (has_more = data3.getHas_more()) != null) {
                    zBooleanValue = has_more.booleanValue();
                } else {
                    zBooleanValue = true;
                }
                infiniStickerPanelScene4.K = zBooleanValue;
                InfiniStickerPanelScene infiniStickerPanelScene5 = infiniStickerPanelScene3;
                if (!infiniStickerPanelScene5.K && (searchStickerRecyclerViewAdapter4 = infiniStickerPanelScene5.z) != null) {
                    searchStickerRecyclerViewAdapter4.LLLLJI(true);
                }
                InfoStickerListModel data4 = response.getData();
                if (data4 != null && (sticker_list2 = data4.getSticker_list()) != null && (searchStickerRecyclerViewAdapter3 = infiniStickerPanelScene3.z) != null) {
                    searchStickerRecyclerViewAdapter3.LLLLIL(sticker_list2);
                }
                infiniStickerPanelScene3.LLJJJIL().LIZJ(strLIZ2);
            }

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public final void onFail(InfoStickerListResponse infoStickerListResponse, ExceptionResult exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                infiniStickerPanelScene3.LLJJJIL().LIZIZ(strLIZ2, infoStickerListResponse, exception);
            }
        });
    }

    public C1378770lsG(InfiniStickerPanelScene infiniStickerPanelScene) {
        this.b = infiniStickerPanelScene;
    }

    @Override // X.InterfaceC1380260luf
    public final void LIZIZ(int i, RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
    }

    @Override // X.InterfaceC1380260luf
    public final void LIZ(RecyclerView.ViewHolder holder, int i) {
        int spanCount;
        int itemCount;
        GridLayoutManager gridLayoutManager;
        Intrinsics.checkNotNullParameter(holder, "holder");
        RecyclerView recyclerViewLLJLLIL = this.b.LLJLLIL();
        if (recyclerViewLLJLLIL == null) {
            return;
        }
        int childCount = recyclerViewLLJLLIL.getChildCount();
        RecyclerView.LayoutManager layoutManager = recyclerViewLLJLLIL.getLayoutManager();
        if ((layoutManager instanceof GridLayoutManager) && (gridLayoutManager = (GridLayoutManager) layoutManager) != null) {
            spanCount = gridLayoutManager.getSpanCount();
        } else {
            spanCount = 4;
        }
        int i2 = i + childCount + spanCount;
        RecyclerView.Adapter adapter = recyclerViewLLJLLIL.getAdapter();
        if (adapter != null) {
            itemCount = adapter.getItemCount();
        } else {
            itemCount = UserPublishActiveness.INVALID_VALUE;
        }
        if (i2 >= itemCount) {
            LIZJ();
        }
    }
}
