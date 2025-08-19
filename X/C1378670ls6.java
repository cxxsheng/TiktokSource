package X;

import android.text.Editable;
import android.widget.EditText;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.gamora.editor.sticker.panel.EditStickerPanelScene;
import com.ss.android.ugc.gamora.editor.sticker.panel.data.InfoStickerRepositoryImpl;
import com.ss.android.ugc.gamora.editor.sticker.panel.ui.SearchStickerRecyclerViewAdapter;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import com.ss.ugc.effectplatform.model.net.InfoStickerListModel;
import com.ss.ugc.effectplatform.model.net.InfoStickerListResponse;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ls6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1378670ls6 implements Function0<Unit>, InterfaceC1380260luf {
    public boolean a;
    public final /* synthetic */ EditStickerPanelScene b;

    @Override // kotlin.jvm.functions.Function0
    public final /* bridge */ /* synthetic */ Unit invoke() {
        LIZJ();
        return Unit.INSTANCE;
    }

    public final void LIZJ() {
        Editable text;
        Editable text2;
        String string;
        EditStickerPanelScene editStickerPanelScene = this.b;
        if (!editStickerPanelScene.G || this.a) {
            return;
        }
        this.a = true;
        int itemCount = 0;
        String str = "";
        if (editStickerPanelScene.H) {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            final C1378960lsZ c1378960lsZ = new C1378960lsZ();
            String creationId = this.b.LLJLLIL().getEditContextModel().getCreationId();
            if (creationId != null) {
                str = creationId;
            }
            c1378960lsZ.LJI = str;
            c1378960lsZ.LIZIZ = "search";
            c1378960lsZ.LIZ = "recommend_load_more";
            InfoStickerRepositoryImpl infoStickerRepositoryImplYk1 = this.b.LLJJL().Yk1();
            SearchStickerRecyclerViewAdapter searchStickerRecyclerViewAdapter = this.b.v;
            if (searchStickerRecyclerViewAdapter != null) {
                itemCount = searchStickerRecyclerViewAdapter.getItemCount();
            }
            final EditStickerPanelScene editStickerPanelScene2 = this.b;
            infoStickerRepositoryImplYk1.LJIILJJIL(itemCount, new IEffectPlatformBaseListener<InfoStickerListResponse>() { // from class: X.0lsY
                @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                public final void onSuccess(InfoStickerListResponse infoStickerListResponse) {
                    boolean zBooleanValue;
                    List<InfoStickerEffect> sticker_list;
                    SearchStickerRecyclerViewAdapter searchStickerRecyclerViewAdapter2;
                    SearchStickerRecyclerViewAdapter searchStickerRecyclerViewAdapter3;
                    Boolean has_more;
                    InfoStickerListResponse response = infoStickerListResponse;
                    Intrinsics.checkNotNullParameter(response, "response");
                    EditStickerPanelScene editStickerPanelScene3 = editStickerPanelScene2;
                    InfoStickerListModel data = response.getData();
                    if (data != null && (has_more = data.getHas_more()) != null) {
                        zBooleanValue = has_more.booleanValue();
                    } else {
                        zBooleanValue = true;
                    }
                    editStickerPanelScene3.G = zBooleanValue;
                    EditStickerPanelScene editStickerPanelScene4 = editStickerPanelScene2;
                    if (!editStickerPanelScene4.G && (searchStickerRecyclerViewAdapter3 = editStickerPanelScene4.v) != null) {
                        searchStickerRecyclerViewAdapter3.LLLLJI(true);
                    }
                    InfoStickerListModel data2 = response.getData();
                    if (data2 != null && (sticker_list = data2.getSticker_list()) != null && (searchStickerRecyclerViewAdapter2 = editStickerPanelScene2.v) != null) {
                        searchStickerRecyclerViewAdapter2.LLLLIL(sticker_list);
                    }
                    C1378960lsZ c1378960lsZ2 = c1378960lsZ;
                    long j = jCurrentTimeMillis;
                    c1378960lsZ2.LIZLLL = true;
                    c1378960lsZ2.LIZJ = System.currentTimeMillis() - j;
                    C1379300lt7.LIZJ(c1378960lsZ2);
                    this.a = false;
                }

                @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                public final void onFail(InfoStickerListResponse infoStickerListResponse, ExceptionResult exception) {
                    int status_code;
                    String message;
                    InfoStickerListResponse infoStickerListResponse2 = infoStickerListResponse;
                    Intrinsics.checkNotNullParameter(exception, "exception");
                    C1378960lsZ c1378960lsZ2 = c1378960lsZ;
                    long j = jCurrentTimeMillis;
                    c1378960lsZ2.LIZLLL = false;
                    if (infoStickerListResponse2 != null) {
                        status_code = infoStickerListResponse2.getStatus_code();
                    } else {
                        status_code = 0;
                    }
                    c1378960lsZ2.LJ = status_code;
                    if (infoStickerListResponse2 == null || (message = infoStickerListResponse2.getMessage()) == null) {
                        message = "";
                    }
                    c1378960lsZ2.LJFF = message;
                    c1378960lsZ2.LIZJ = System.currentTimeMillis() - j;
                    C1379300lt7.LIZJ(c1378960lsZ2);
                    this.a = false;
                }
            });
            return;
        }
        EditText editTextLLJLLL = editStickerPanelScene.LLJLLL();
        Editable text3 = null;
        if (editTextLLJLLL != null) {
            text = editTextLLJLLL.getText();
        } else {
            text = null;
        }
        if (String.valueOf(text).length() == 0) {
            return;
        }
        final long jCurrentTimeMillis2 = System.currentTimeMillis();
        final C1378960lsZ c1378960lsZ2 = new C1378960lsZ();
        EditStickerPanelScene editStickerPanelScene3 = this.b;
        String creationId2 = editStickerPanelScene3.LLJLLIL().getEditContextModel().getCreationId();
        if (creationId2 == null) {
            creationId2 = "";
        }
        c1378960lsZ2.LJI = creationId2;
        EditText editTextLLJLLL2 = editStickerPanelScene3.LLJLLL();
        if (editTextLLJLLL2 != null) {
            text3 = editTextLLJLLL2.getText();
        }
        String strValueOf = String.valueOf(text3);
        Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
        c1378960lsZ2.LJII = strValueOf;
        c1378960lsZ2.LIZ = "search_load_more";
        InfoStickerRepositoryImpl infoStickerRepositoryImplYk12 = this.b.LLJJL().Yk1();
        EditText editTextLLJLLL3 = this.b.LLJLLL();
        if (editTextLLJLLL3 != null && (text2 = editTextLLJLLL3.getText()) != null && (string = text2.toString()) != null) {
            str = string;
        }
        SearchStickerRecyclerViewAdapter searchStickerRecyclerViewAdapter2 = this.b.v;
        if (searchStickerRecyclerViewAdapter2 != null) {
            itemCount = searchStickerRecyclerViewAdapter2.getItemCount();
        }
        final EditStickerPanelScene editStickerPanelScene4 = this.b;
        infoStickerRepositoryImplYk12.LJIJ(str, itemCount, new IEffectPlatformBaseListener<InfoStickerListResponse>() { // from class: X.0lsW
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
                    SearchStickerRecyclerViewAdapter searchStickerRecyclerViewAdapter5 = editStickerPanelScene4.v;
                    if (searchStickerRecyclerViewAdapter5 != null) {
                        searchStickerRecyclerViewAdapter5.LLLLL(true);
                    }
                    editStickerPanelScene4.LLLIIL();
                    return;
                }
                EditStickerPanelScene editStickerPanelScene5 = editStickerPanelScene4;
                InfoStickerListModel data3 = response.getData();
                if (data3 != null && (has_more = data3.getHas_more()) != null) {
                    zBooleanValue = has_more.booleanValue();
                } else {
                    zBooleanValue = true;
                }
                editStickerPanelScene5.G = zBooleanValue;
                EditStickerPanelScene editStickerPanelScene6 = editStickerPanelScene4;
                if (!editStickerPanelScene6.G && (searchStickerRecyclerViewAdapter4 = editStickerPanelScene6.v) != null) {
                    searchStickerRecyclerViewAdapter4.LLLLJI(true);
                }
                InfoStickerListModel data4 = response.getData();
                if (data4 != null && (sticker_list2 = data4.getSticker_list()) != null && (searchStickerRecyclerViewAdapter3 = editStickerPanelScene4.v) != null) {
                    searchStickerRecyclerViewAdapter3.LLLLIL(sticker_list2);
                }
                C1378960lsZ c1378960lsZ3 = c1378960lsZ2;
                long j = jCurrentTimeMillis2;
                c1378960lsZ3.LIZLLL = true;
                c1378960lsZ3.LIZJ = System.currentTimeMillis() - j;
                CreativeMonitorExperiment.LJII("tool_performance_infosticker_search", new ALambdaS913S0100000_29(c1378960lsZ3, 1167));
                this.a = false;
            }

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public final void onFail(InfoStickerListResponse infoStickerListResponse, ExceptionResult exception) {
                int status_code;
                String message;
                InfoStickerListResponse infoStickerListResponse2 = infoStickerListResponse;
                Intrinsics.checkNotNullParameter(exception, "exception");
                C1378960lsZ c1378960lsZ3 = c1378960lsZ2;
                long j = jCurrentTimeMillis2;
                c1378960lsZ3.LIZLLL = false;
                if (infoStickerListResponse2 != null) {
                    status_code = infoStickerListResponse2.getStatus_code();
                } else {
                    status_code = 0;
                }
                c1378960lsZ3.LJ = status_code;
                if (infoStickerListResponse2 == null || (message = infoStickerListResponse2.getMessage()) == null) {
                    message = "";
                }
                c1378960lsZ3.LJFF = message;
                c1378960lsZ3.LIZJ = System.currentTimeMillis() - j;
                CreativeMonitorExperiment.LJII("tool_performance_infosticker_search", new ALambdaS913S0100000_29(c1378960lsZ3, 1167));
                this.a = false;
            }
        });
    }

    public C1378670ls6(EditStickerPanelScene editStickerPanelScene) {
        this.b = editStickerPanelScene;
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
        RecyclerView recyclerViewLLJZIJLIL = this.b.LLJZIJLIL();
        if (recyclerViewLLJZIJLIL == null) {
            return;
        }
        int childCount = recyclerViewLLJZIJLIL.getChildCount();
        RecyclerView.LayoutManager layoutManager = recyclerViewLLJZIJLIL.getLayoutManager();
        if ((layoutManager instanceof GridLayoutManager) && (gridLayoutManager = (GridLayoutManager) layoutManager) != null) {
            spanCount = gridLayoutManager.getSpanCount();
        } else {
            spanCount = 4;
        }
        int i2 = i + childCount + spanCount;
        RecyclerView.Adapter adapter = recyclerViewLLJZIJLIL.getAdapter();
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
