package com.bytedance.android.live.browser.jsbridge;

import X.AbstractC1428550nAY;
import X.InterfaceC1428390nAI;
import X.InterfaceC1428410nAK;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import io.reactivex.Observable;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* loaded from: classes25.dex */
public interface IStateObservingService {

    public interface IObservableState extends InterfaceC1428410nAK {
        Observable<JsonElement> LIZ(String str);

        @Override // X.InterfaceC1428410nAK
        /* synthetic */ String getKey();
    }

    <T> void registerStaticState(Function1<? super DataCenter, ? extends AbstractC1428550nAY<? extends T>> function1);

    Map<String, InterfaceC1428410nAK> u1();

    <T> void v1(ObservableState<T> observableState, T t2);

    public static abstract class ObservableState<T> implements InterfaceC1428390nAI<T> {
        public final String LIZ;

        @Override // X.InterfaceC1428390nAI
        public String getKeyString() {
            return this.LIZ;
        }

        public static final class CurrentEpisode extends ObservableState<Episode> {
            public static final CurrentEpisode LIZIZ = new CurrentEpisode();

            public CurrentEpisode() {
                super("current_episode");
            }
        }

        public static final class CurrentLiveMultiTabInfo extends ObservableState<JsonObject> {
            public static final CurrentLiveMultiTabInfo INSTANCE = new CurrentLiveMultiTabInfo();

            public CurrentLiveMultiTabInfo() {
                super("current_live_multitab_info");
            }
        }

        public static final class CurrentRoom extends ObservableState<IRoom> {
            public static final CurrentRoom LIZIZ = new CurrentRoom();

            public CurrentRoom() {
                super("current_room");
            }
        }

        public static final class CurrentUser extends ObservableState<IBaseUser> {
            public static final CurrentUser LIZIZ = new CurrentUser();

            public CurrentUser() {
                super("current_user");
            }
        }

        public static final class RoomMessage extends ObservableState<JsonObject> {
            public static final RoomMessage LIZIZ = new RoomMessage();

            public RoomMessage() {
                super("room_message");
            }
        }

        public ObservableState(String str) {
            this.LIZ = str;
        }
    }

    public static abstract class StaticState<T> implements InterfaceC1428390nAI<T> {
        public final String LIZ;

        @Override // X.InterfaceC1428390nAI
        public String getKeyString() {
            return this.LIZ;
        }

        public static final class AdLog extends StaticState<JsonObject> {
            public static final AdLog LIZIZ = new AdLog();

            public AdLog() {
                super("adlog");
            }
        }

        public static final class Cache extends StaticState<JsonObject> {
            public static final Cache INSTANCE = new Cache();

            public Cache() {
                super("localCache");
            }
        }

        public static final class DouPlus extends StaticState<JsonObject> {
            public static final DouPlus LIZIZ = new DouPlus();

            public DouPlus() {
                super("dou_plus");
            }
        }

        public static final class Game extends StaticState<JsonObject> {
            public static final Game LIZIZ = new Game();

            public Game() {
                super("game");
            }
        }

        public static final class Linkmic extends StaticState<JsonObject> {
            public static final Linkmic LIZIZ = new Linkmic();

            public Linkmic() {
                super("linkmic");
            }
        }

        public static final class Log extends StaticState<JsonObject> {
            public static final Log LIZIZ = new Log();

            public Log() {
                super("log");
            }
        }

        public static final class Prefetch extends StaticState<JsonObject> {
            public static final Prefetch LIZIZ = new Prefetch();

            public Prefetch() {
                super("prefetch");
            }
        }

        public static final class Setting extends StaticState<JsonObject> {
            public static final Setting LIZIZ = new Setting();

            public Setting() {
                super("setting");
            }
        }

        public static final class Storage extends StaticState<JsonObject> {
            public static final Storage LIZIZ = new Storage();

            public Storage() {
                super("storage");
            }
        }

        public StaticState(String str) {
            this.LIZ = str;
        }
    }
}
